package subway.service;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.WeightedMultigraph;
import subway.domain.*;

import java.util.List;

public class Service {
    public List<String> getDijkstraDistance(Station start, Station end, StationGroup stationGroup) {
        WeightedMultigraph<String, DefaultWeightedEdge> graph = getWeightedEdgeWeightedMultigraph(stationGroup);

        for (StationPair stationPair : stationGroup.stationPairs()) {
            Station station1 = stationPair.getStationPair().getFirst();
            Station station2 = stationPair.getStationPair().getLast();

            graph.setEdgeWeight(graph.addEdge(station1.getName(), station2.getName()), stationPair.getDistance());
            graph.setEdgeWeight(graph.addEdge(station2.getName(), station1.getName()), stationPair.getDistance());
        }

        try {
            DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
            return dijkstraShortestPath.getPath(start.getName(), end.getName()).getVertexList();
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("[ERROR] 출발역과 도착역이 연결되어 있지 않습니다.");
        }

    }


    public List<String> getDijkstraTime(Station start, Station end, StationGroup stationGroup) {
        WeightedMultigraph<String, DefaultWeightedEdge> graph = getWeightedEdgeWeightedMultigraph(stationGroup);

        for (StationPair stationPair : stationGroup.stationPairs()) {
            Station station1 = stationPair.getStationPair().getFirst();
            Station station2 = stationPair.getStationPair().getLast();

            graph.setEdgeWeight(graph.addEdge(station1.getName(), station2.getName()), stationPair.getTime());
            graph.setEdgeWeight(graph.addEdge(station2.getName(), station1.getName()), stationPair.getTime());
        }

        try {
            DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
            return dijkstraShortestPath.getPath(start.getName(), end.getName()).getVertexList();
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("[ERROR] 출발역과 도착역이 연결되어 있지 않습니다.");
        }
    }

    private WeightedMultigraph<String, DefaultWeightedEdge> getWeightedEdgeWeightedMultigraph(StationGroup stationGroup) {
        WeightedMultigraph<String, DefaultWeightedEdge> graph
                = new WeightedMultigraph(DefaultWeightedEdge.class);

        for (Station station : stationGroup.stations()) {
            graph.addVertex(station.getName());
        }
        return graph;
    }
}
