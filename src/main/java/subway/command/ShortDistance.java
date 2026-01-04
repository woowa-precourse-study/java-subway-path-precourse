package subway.command;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.WeightedMultigraph;
import subway.controller.Controller;
import subway.controller.InputView;
import subway.controller.OutputView;
import subway.domain.Station;
import subway.domain.StationPair;
import subway.domain.StationRepository;
import subway.service.Service;

import java.util.List;

public class ShortDistance implements Command {
    private final InputView inputView;
    private final Service service;

    public ShortDistance(InputView inputView, Service service) {
        this.inputView=inputView;
        this.service=service;
    }

    @Override
    public void execute() {
        calculateDistance();
    }

    public void calculateDistance() {
        Station start=StationRepository.findByName(inputView.readStartStation());
        Station end=StationRepository.findByName(inputView.readEndStation());
        StationRepository.validateDifferentStation(start,end);

        List<String> shortestPath = service.getDijkstraDistance(start, end);

        int totalDistance=0;
        int totalTime=0;
        for (int i=0;i<shortestPath.size()-1;i++){
            Station s1=StationRepository.findByName(shortestPath.get(i));
            Station s2=StationRepository.findByName(shortestPath.get(i+1));
            StationPair sp=StationRepository.findByNames(s1,s2);
            totalDistance+=sp.getDistance();
            totalTime+=sp.getTime();
        }

        OutputView.printDistanceResult(shortestPath,totalDistance,totalTime);
    }


}


