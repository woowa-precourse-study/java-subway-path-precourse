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
import java.util.Set;
import java.util.function.Supplier;

public class Controller {
    private Map<String, Command> commands = new HashMap<>();
    private final InputView inputView;
    private final Service service;
    public static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
        initCommands();
        initSetting();

    }

    public void run() {

        while (true){
            String input = doRetry(inputView::readMessage);

            if (input.equals("Q")){
                return;
            }

//            String choice = doRetry(inputView::readChoice);
//
//            if (choice.equals("B")){
//                continue;
//            }
//
//            Command command = commands.get(choice);
//            command.execute();
//            doRetryCommand(command);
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
        commands.put("1", new ShortDistance(inputView,service));
        commands.put("2", new ShortTime(inputView,service));
        commands.put("Q", new Quit());
    }

    private void initSetting() {
        StationRepository.addStation(new Station("교대역"));
        StationRepository.addStation(new Station("강남역"));
        StationRepository.addStation(new Station("역삼역"));
        StationRepository.addStation(new Station("남부터미널역"));
        StationRepository.addStation(new Station("양재역"));
        StationRepository.addStation(new Station("양재시민의숲역"));
        StationRepository.addStation(new Station("매봉역"));

        LineRepository.addLine(new Line("2호선"));
        LineRepository.addLine(new Line("3호선"));
        LineRepository.addLine(new Line("신분당선"));

        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("교대역"),
                StationRepository.findByName("강남역")),2,3));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("강남역"),
                StationRepository.findByName("역삼역")),2,3));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("교대역"),
                StationRepository.findByName("남부터미널역")),3,2));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("남부터미널역"),
                StationRepository.findByName("양재역")),6,5));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("양재역"),
                StationRepository.findByName("매봉역")),1,1));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("강남역"),
                StationRepository.findByName("양재역")),2,8));
        StationRepository.addStationPair(new StationPair(List.of(StationRepository.findByName("양재역"),
                StationRepository.findByName("양재시민의숲역")),10,3));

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


