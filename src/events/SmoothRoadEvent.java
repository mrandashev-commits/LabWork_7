package events;

import model.Trader;

public class SmoothRoadEvent extends Event {
    public SmoothRoadEvent() {
        super("Ровная дорога");
    }

    @Override
    public void apply(Trader trader) {
        int newSpeed = Math.min(5, trader.getSpeed() + 2);
        trader.setSpeed(newSpeed);
        System.out.println("Скорость повышена на 2 лиги (до " + newSpeed + ").");
    }
}
