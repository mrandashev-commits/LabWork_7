package events;

import model.Trader;

public class NormalDayEvent extends Event {
    public NormalDayEvent() {
        super("Обычный день");
    }

    @Override
    public void apply(Trader trader) {
        System.out.println("Ничего не произошло.");
    }
}


