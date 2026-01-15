package subway.domain;

import java.util.*;

public class StationGroup {
    private final List<Station> stations = new ArrayList<>();
    private final List<StationPair> stationPairs = new ArrayList<>();

    public StationGroup() {}

    public List<Station> stations() {
        return Collections.unmodifiableList(stations);
    }

    public List<StationPair> stationPairs() {
        return Collections.unmodifiableList(stationPairs);
    }


    public void addStation(Station station) {
        stations.add(station);
    }

    public void addStationPair(StationPair stationPair) {
        stationPairs.add(stationPair);
    }

    public void validateDifferentStation(Station station1,Station station2){
        if (station1==station2){
            throw new IllegalArgumentException("[ERROR] 출발역과 도착역이 동일합니다.");
        }
    }


    public Station findByName(String name) {
        Optional<Station> station = stations.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return station.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 등록되지 않은 역입니다.")
        );
    }

    public StationPair findByNames(Station station1, Station station2) {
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

    public boolean deleteStation(String name) {
        return stations.removeIf(station -> Objects.equals(station.getName(), name));
    }

    public void deleteAll() {
        stations.clear();
    }
}
