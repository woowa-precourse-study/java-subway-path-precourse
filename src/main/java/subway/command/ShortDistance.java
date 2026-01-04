package subway.command;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.WeightedMultigraph;
import subway.controller.InputView;
import subway.controller.OutputView;
import subway.domain.Station;
import subway.domain.StationPair;
import subway.domain.StationRepository;

import java.util.List;

public class ShortDistance implements Command {
    private final InputView inputView;

    public ShortDistance(InputView inputView) {
        this.inputView=inputView;
    }

    @Override
    public void execute() {
        calculateDistance();
    }

    public void calculateDistance() {
        Station start=StationRepository.findByName(inputView.readStartStation());
        Station end=StationRepository.findByName(inputView.readEndStation());

        WeightedMultigraph<String, DefaultWeightedEdge> graph
                = new WeightedMultigraph(DefaultWeightedEdge.class);

        for (Station station:StationRepository.stations()){
            graph.addVertex(station.getName());
        }

        for (StationPair stationPair:StationRepository.stationPairs()){
            Station station1=stationPair.getStationPair().getFirst();
            Station station2=stationPair.getStationPair().getLast();

            graph.setEdgeWeight(graph.addEdge(station1.getName(), station2.getName()), stationPair.getDistance());
            graph.setEdgeWeight(graph.addEdge(station2.getName(), station1.getName()), stationPair.getDistance());

        }

        DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
        List<String> shortestPath = dijkstraShortestPath.getPath(start.getName(), end.getName()).getVertexList();


        OutputView.printDistanceResult(shortestPath);
    }
}


