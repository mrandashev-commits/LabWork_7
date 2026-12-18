package events;

import model.Trader;

public class BrokenWheelEvent extends Event {
    public BrokenWheelEvent() {
        super("Сломалось колесо");
    }

    @Override
    public void apply(Trader trader) {
        trader.setSpeed(0);
        System.out.println("День впустую, торговец чинит колесо.");
    }
}
