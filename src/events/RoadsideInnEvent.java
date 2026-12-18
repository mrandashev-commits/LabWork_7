package events;

import model.Goods;
import model.Trader;
import service.GoodsGenerator;
import java.util.Random;

public class RoadsideInnEvent extends Event {
    private final Random random = new Random();
    private final GoodsGenerator generator = new GoodsGenerator();

    public RoadsideInnEvent() {
        super("Придорожный трактир");
    }

    @Override
    public void apply(Trader trader) {
        if (!random.nextBoolean()) {
            System.out.println("Торговец проехал мимо трактира.");
            return;
        }

        trader.setSpeed(0);

        double foodCost = Math.min(trader.getMoney(), 10);

        trader.setMoney(trader.getMoney() - foodCost);
        System.out.printf("Еда и ночлег: %.2f монет.%n", foodCost);

        if (random.nextBoolean()) {
            Goods goods = trader.getRandomGoods();

            if (goods != null) {
                double price = goods.calculateFinalPrice();
                trader.removeGoods(goods);
                trader.setMoney(trader.getMoney() + price);
                System.out.printf("Продан товар: %s за %.2f монет.%n", goods.getType().getTitle(), price);
            }

            else {
                System.out.println("Нет товаров для продажи.");
            }
        }

        else {
            Goods goods = generator.generateGoods();
            double price = goods.getPurchasePrice() * goods.getQuantity();

            if (trader.getMoney() >= price && trader.addGoods(goods)) {
                trader.setMoney(trader.getMoney() - price);
                System.out.printf("Куплен товар: %s за %.2f монет.%n", goods.getType().getTitle(), price);
            }

            else {
                System.out.println("Не хватает денег или места в телеге.");
            }
        }
    }
}
