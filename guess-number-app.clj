(ns user)

(def state (atom nil))

(defn calc-guess [min max]
  (quot (+ min max) 2))

(defn start [min max]
  (reset! state {:min min
                 :max max})
  "Приложение готово!")

(defn guess-number []
  (let [{:keys [min max]} @state]
    (calc-guess min max)))

(defn smaller []
  (let [{:keys [min max]} @state
        guess (calc-guess min max)
        new-max (dec guess)]
    (if (< new-max min)
      (println "Диапазон исчерпан")
      (swap! state assoc :max new-max))
    (let [{:keys [min max]} @state]
      (calc-guess min max))))

(defn bigger []
  (let [{:keys [min max]} @state
        guess (calc-guess min max)
        new-min (inc guess)]
    (if (> new-min max)
      (println "Диапазон исчерпан")
      (swap! state assoc :min new-min))
    (let [{:keys [min max]} @state]
      (calc-guess min max))))