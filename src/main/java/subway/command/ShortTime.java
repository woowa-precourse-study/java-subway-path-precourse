package subway.command;

import subway.controller.InputView;

public class ShortTime implements Command {
    private final InputView inputView;

    public ShortTime(InputView inputView) {
        this.inputView=inputView;
    }

    @Override
    public void execute() {
        calculateTime();
    }

    public void calculateTime() {

    }
}


