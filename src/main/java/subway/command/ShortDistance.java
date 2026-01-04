package subway.command;

import subway.controller.InputView;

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

    }
}


