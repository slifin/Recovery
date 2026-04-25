(ns recovery.core
  (:require [reitit.ring :as ring]
            [ring.adapter.jetty :as jetty]
            [ring.middleware.flash :refer [wrap-flash]]
            [ring.middleware.session :refer [wrap-session]]
            [hiccup2.core :as h]
            [recovery.html.index :refer [html]]))


(def app
  (ring/ring-handler
    (ring/router
      ["/" {:get (fn [req]
                   {:status 200
                    :headers {"Content-Type" "text/html"}
                    :body (str (h/html (html req)))})
            :post (fn [_]
                    {:status 303
                     :headers {"Location" "/"}})}])
    (ring/routes
      (ring/create-resource-handler {:path "/"}))))


(defn main
  [ring-handler opts]
  (System/setProperty "org.slf4j.simpleLogger.log.org.eclipse.jetty" "warn")
  (jetty/run-jetty
    (-> ring-handler wrap-flash wrap-session)
    opts))


(defn -main
  [& args]
  (main #'app {:port 80}))




