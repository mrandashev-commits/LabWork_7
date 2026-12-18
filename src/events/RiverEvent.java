package events;

import model.Trader;
import java.util.Random;

public class RiverEvent extends Event {
    private final Random random = new Random();

    public RiverEvent() {
        super("Река");
    }

    @Override
    public void apply(Trader trader) {
        int traveled = trader.getTraveledDistance();
        if (traveled > 0) {
            int lost = 1 + random.nextInt(Math.min(3, traveled));
            trader.setTraveledDistance(traveled - lost);
            trader.setSpeed(0);
            System.out.println("Искал брод, потерял " + lost + " лиг пути.");
        } else {
            trader.setSpeed(0);
            System.out.println("Искал брод у самого старта, день потрачен.");
        }
    }
}

