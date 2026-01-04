package subway.domain;

import java.util.*;

public class StationRepository {
    private static final List<Station> stations = new ArrayList<>();
    private static final List<StationPair> stationPairs = new ArrayList<>();

    public static List<Station> stations() {
        return Collections.unmodifiableList(stations);
    }

    public static List<StationPair> stationPairs() {
        return Collections.unmodifiableList(stationPairs);
    }


    public static void addStation(Station station) {
        stations.add(station);
    }

    public static void addStationPair(StationPair stationPair) {
        stationPairs.add(stationPair);
    }

    public static Station findByName(String name) {
        Optional<Station> crew = stations.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return crew.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 등록되지 않은 역입니다.")
        );
    }

    public static boolean deleteStation(String name) {
        return stations.removeIf(station -> Objects.equals(station.getName(), name));
    }

    public static void deleteAll() {
        stations.clear();
    }
}
