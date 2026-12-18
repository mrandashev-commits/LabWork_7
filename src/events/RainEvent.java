package events;

import model.Goods;
import model.Trader;
import java.util.Random;

public class RainEvent extends Event {
    private final Random random = new Random();

    public RainEvent() {
        super("Дождь");
    }

    @Override
    public void apply(Trader trader) {
        int newSpeed = Math.max(1, trader.getSpeed() - 2);
        trader.setSpeed(newSpeed);
        System.out.println("Скорость снижена на 2 лиги.");

        if (random.nextInt(100) < 30) {
            Goods goods = trader.getRandomGoods();
            if (goods != null) {
                goods.spoil();
                System.out.println("Из-за дождя испортился товар: " + goods.getType().getTitle());
            }
        }
    }
}
