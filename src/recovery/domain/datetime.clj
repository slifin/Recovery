(ns recovery.domain.datetime
  (:import [java.time LocalDateTime]))


(defn now
  []
  (subs (str (LocalDateTime/now)) 0 16))
