(ns recovery.html.index
  (:require [recovery.domain.symptoms :refer [get-timeline]]
            [recovery.database :refer [db]]
            [recovery.domain.datetime :refer [now]]))


(defn editor
  [{:keys [params]}]
  [:fieldset
   [:legend "Add event"]
   [:form {:method :post}
    [:div (str params)]
    [:table
     [:tr
      [:td
       [:label {:for "datetime"} "Date and Time: "]]
      [:td
       [:input {:type :datetime-local :name "datetime" :value (now)}]]]
     [:tr
      [:td
       [:label {:for "event"} "Event:"]]
      [:td
       [:textarea {:name "event"}]]]]
    [:input {:type :submit :value "Add"}]]])


(defn timeline-item
  [{:symptom_timeline/keys [symptom_type] :as events}]
  [:div
   [:div (str symptom_type)]
   [:div (str events)]])


(defn results
  []
  (let [events (get-timeline db)]
    [:fieldset
     [:legend "Results"]
     (map timeline-item events)]))


(defn html
  [request]
  [:html {:lang "en"}
   [:head
    [:meta {:charset "UTF-8"}]
    [:title "Symptom Tracking"]
    [:style ":root {color-scheme: dark; font-family:Helvetica}"]]
   [:body
    [:h1 "Symptom Tracking"]
    (editor request)
    (results)]])



