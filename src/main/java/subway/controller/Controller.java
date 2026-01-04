package subway.controller;

import subway.command.Command;
import subway.command.ShortDistance;
import subway.command.Quit;
import subway.command.ShortTime;
import subway.domain.Line;
import subway.domain.LineRepository;
import subway.domain.Station;
import subway.domain.StationRepository;
import subway.service.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class Controller {
    private Map<String, Command> commands = new HashMap<>();
    private final InputView inputView;
    private final Service service;
    static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
        initCommands();
        initSetting();

    }

    public void run() {

        while (true){
            String input = doRetry(
                    inputView::readMessage,
                    "[ERROR] 유효하지 입력입니다."
            );

            if (input.equals("Q")){
                return;
            }

            String choice = doRetry(
                    inputView::readChoice,
                    "[ERROR] 유효하지 입력입니다."
            );

            if (choice.equals("B")){
                continue;
            }

            Command command = commands.get(choice);
            command.execute();

        }


    }

    private void initCommands() {
        commands.put("1", new ShortDistance(inputView));
        commands.put("2", new ShortTime(inputView));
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





    }

    private <T> T doRetry(Supplier<T> action, String errorMessage) {
        int retry = 0;
        while (true) {
            try {
                return action.get();
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(errorMessage);

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}


