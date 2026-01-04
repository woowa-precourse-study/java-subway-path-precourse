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

    public static  void validateDifferentStation(Station station1,Station station2){
        if (station1==station2){
            throw new IllegalArgumentException("[ERROR] 출발역과 도착역이 동일합니다.");
        }
    }


    public static Station findByName(String name) {
        Optional<Station> station = stations.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return station.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 등록되지 않은 역입니다.")
        );
    }

    public static StationPair findByNames(Station station1, Station station2) {
        Optional<StationPair> stationPair = stationPairs.stream()
                .filter(a -> a.getStationPair().equals(List.of(station1,station2)))
                .findFirst();

        if (stationPair.isEmpty()){
            stationPair = stationPairs.stream()
                    .filter(a -> a.getStationPair().equals(List.of(station1,station2)))
                    .findFirst();
        }

        return stationPair.orElseThrow(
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
