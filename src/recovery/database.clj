(ns recovery.database
  (:require [sqlite4clj.core :as d]))


(defonce db
  (d/init-db! "recovery.db" {:pool-size 4}))
