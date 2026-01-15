package subway.controller;

import subway.command.Command;
import subway.command.ShortDistance;
import subway.command.Quit;
import subway.command.ShortTime;
import subway.domain.*;
import subway.service.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Controller {
    private Map<String, Command> commands = new HashMap<>();
    private final InputView inputView;
    private final Service service;
    private final StationGroup stationGroup = new StationGroup();
    private final LineGroup lineGroup = new LineGroup();
    public static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
        initSetting();
        initCommands();
    }

    public void run() {
        while (true){
            String input = doRetry(inputView::readMessage);

            if (input.equals("Q")){
                return;
            }
            doRetryCommand();
        }
    }

    private void doRetryCommand() {
        int retry = 0;
        while (true) {
            try {
                String choice = doRetry(inputView::readChoice);

                if (choice.equals("B")){
                    continue;
                }
                Command command = commands.get(choice);
                command.execute();
                break;
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }

    private void initCommands() {
        commands.put("1", new ShortDistance(inputView,service,stationGroup));
        commands.put("2", new ShortTime(inputView,service,stationGroup));
        commands.put("Q", new Quit());
    }

    private void initSetting() {
        stationGroup.addStation(new Station("교대역"));
        stationGroup.addStation(new Station("강남역"));
        stationGroup.addStation(new Station("역삼역"));
        stationGroup.addStation(new Station("남부터미널역"));
        stationGroup.addStation(new Station("양재역"));
        stationGroup.addStation(new Station("양재시민의숲역"));
        stationGroup.addStation(new Station("매봉역"));

        lineGroup.addLine(new Line("2호선"));
        lineGroup.addLine(new Line("3호선"));
        lineGroup.addLine(new Line("신분당선"));


        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("교대역"),
                stationGroup.findByName("강남역")),2,3));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("강남역"),
                stationGroup.findByName("역삼역")),2,3));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("교대역"),
                stationGroup.findByName("남부터미널역")),3,2));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("남부터미널역"),
                stationGroup.findByName("양재역")),6,5));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("양재역"),
                stationGroup.findByName("매봉역")),1,1));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("강남역"),
                stationGroup.findByName("양재역")),2,8));
        stationGroup.addStationPair(new StationPair(List.of(stationGroup.findByName("양재역"),
                stationGroup.findByName("양재시민의숲역")),10,3));

    }

    private <T> T doRetry(Supplier<T> action) {
        int retry = 0;
        while (true) {
            try {
                return action.get();
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}


