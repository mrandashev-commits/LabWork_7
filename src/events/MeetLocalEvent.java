package events;

import model.Trader;
import java.util.Random;

public class MeetLocalEvent extends Event {
    private final Random random = new Random();

    public MeetLocalEvent() {
        super("Встретить местного");
    }

    @Override
    public void apply(Trader trader) {
        int bonus = 3 + random.nextInt(4);
        trader.setTraveledDistance(trader.getTraveledDistance() + bonus);
        System.out.println("Местный показал короткий путь: +" + bonus + " лиг.");
    }
}

