package subway.command;

import subway.controller.InputView;
import subway.controller.OutputView;
import subway.domain.Station;
import subway.domain.StationPair;
import subway.domain.StationGroup;
import subway.service.Service;

import java.util.List;

public class ShortDistance implements Command {
    private final InputView inputView;
    private final Service service;
    private final StationGroup stationGroup;

    public ShortDistance(InputView inputView, Service service, StationGroup stationGroup) {
        this.inputView=inputView;
        this.service=service;
        this.stationGroup = stationGroup;
    }

    @Override
    public void execute() {
        calculateDistance();
    }

    public void calculateDistance() {
        Station start = stationGroup.findByName(inputView.readStartStation());
        Station end = stationGroup.findByName(inputView.readEndStation());
        stationGroup.validateDifferentStation(start,end);

        List<String> shortestPath = service.getDijkstraDistance(start, end, stationGroup);

        int totalDistance=0;
        int totalTime=0;
        for (int i=0;i<shortestPath.size()-1;i++){
            Station s1= stationGroup.findByName(shortestPath.get(i));
            Station s2= stationGroup.findByName(shortestPath.get(i+1));
            StationPair sp= stationGroup.findByNames(s1,s2);
            totalDistance+=sp.getDistance();
            totalTime+=sp.getTime();
        }

        OutputView.printDistanceResult(shortestPath,totalDistance,totalTime);
    }



}


