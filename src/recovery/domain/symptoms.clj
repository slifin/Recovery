(ns recovery.domain.symptoms
  (:require [sqlite4clj.core :as d]))


(defn get-timeline
  [{:keys [reader]}]
  (d/q reader
       ["SELECT event_id, entry, occurred_at
         FROM symptom_timeline
         WHERE is_hidden = 0
         ORDER BY occurred_at DESC
         LIMIT 50"]
       {:result-set-fn d/qualified-keyword-result-set-fn}))

