package subway.domain;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public class StationPair {
    private final List<Station> stationPair;
    private final int distance;
    private final int time;


    public StationPair(List<Station> stationPair, int distance, int time) {
        this.stationPair = stationPair;
        this.distance = distance;
        this.time = time;
    }

    public List<Station> getStationPair() {
        return stationPair;
    }

    public int getDistance() {
        return distance;
    }

    public int getTime() {
        return time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StationPair that = (StationPair) o;
        return Objects.equals(stationPair, that.stationPair);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stationPair);
    }
}
