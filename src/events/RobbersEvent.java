package events;

import model.Goods;
import model.Trader;

public class RobbersEvents extends Event {

    public RobbersEvents() {
        super("Разбойники большой дороги");
    }

    @Override
    public void apply(Trader trader) {
        if (trader.getMoney() > 0) {
            double amount = Math.min(trader.getMoney(), 20);
            trader.setMoney(trader.getMoney() - amount);

            System.out.println("Разбойники забрали " + amount + " монет.");
        }

        else {
            Goods best = trader.getBestGoods();

            if (best != null) {
                trader.removeGoods(best);
                System.out.println("Разбойники забрали товар: " + best);
            }

            else {
                System.out.println("У торговца ничего нет.");
            }
        }
    }
}