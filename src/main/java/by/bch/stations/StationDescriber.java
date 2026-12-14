package by.bch.stations;

import java.util.HashMap;
import java.util.Map;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    // Заменили цепочку if на таблицу (Map) с описаниями
    private final Map<StationType, java.util.function.Function<Station, String>> descriptions = new HashMap<>();

    public StationDescriber() {
        descriptions.put(StationType.PASSENGER, 
            s -> s.getName() + ": пассажирская станция, посадка и высадка");
        descriptions.put(StationType.FREIGHT, 
            s -> s.getName() + ": грузовая станция, погрузка и выгрузка");
        descriptions.put(StationType.SORTING, 
            s -> s.getName() + ": сортировочная станция, формирование составов");
        // Добавляем наш новый элемент варианта
        descriptions.put(StationType.BORDER, 
            s -> s.getName() + ": пограничная станция, таможенный контроль");
    }

    public String describe(Station station) {
        var description = descriptions.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return description.apply(station);
    }
}
