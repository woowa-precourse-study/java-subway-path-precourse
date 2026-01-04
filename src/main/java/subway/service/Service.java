package subway.service;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.WeightedMultigraph;
import subway.domain.Station;
import subway.domain.StationPair;
import subway.domain.StationRepository;

import java.util.List;

public class Service {
    public List<String> getDijkstraDistance(Station start, Station end) {
        WeightedMultigraph<String, DefaultWeightedEdge> graph = getWeightedEdgeWeightedMultigraph();

        for (StationPair stationPair:StationRepository.stationPairs()){
            Station station1=stationPair.getStationPair().getFirst();
            Station station2=stationPair.getStationPair().getLast();

            graph.setEdgeWeight(graph.addEdge(station1.getName(), station2.getName()), stationPair.getDistance());
            graph.setEdgeWeight(graph.addEdge(station2.getName(), station1.getName()), stationPair.getDistance());
        }

        DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
        List<String> shortestPath = dijkstraShortestPath.getPath(start.getName(), end.getName()).getVertexList();
        return shortestPath;
    }


    public List<String> getDijkstraTime(Station start, Station end) {
        WeightedMultigraph<String, DefaultWeightedEdge> graph = getWeightedEdgeWeightedMultigraph();

        for (StationPair stationPair:StationRepository.stationPairs()){
            Station station1=stationPair.getStationPair().getFirst();
            Station station2=stationPair.getStationPair().getLast();

            graph.setEdgeWeight(graph.addEdge(station1.getName(), station2.getName()), stationPair.getTime());
            graph.setEdgeWeight(graph.addEdge(station2.getName(), station1.getName()), stationPair.getTime());
        }

        DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
        List<String> shortestPath = dijkstraShortestPath.getPath(start.getName(), end.getName()).getVertexList();
        return shortestPath;
    }

    private WeightedMultigraph<String, DefaultWeightedEdge> getWeightedEdgeWeightedMultigraph() {
        WeightedMultigraph<String, DefaultWeightedEdge> graph
                = new WeightedMultigraph(DefaultWeightedEdge.class);

        for (Station station: StationRepository.stations()){
            graph.addVertex(station.getName());
        }
        return graph;
    }
}
