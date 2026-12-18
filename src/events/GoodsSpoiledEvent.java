package events;

import model.Goods;
import model.Trader;

public class GoodsSpoiledEvent extends Event {
    public GoodsSpoiledEvent() {
        super("Товар испортился");
    }

    @Override
    public void apply(Trader trader) {
        Goods goods = trader.getRandomGoods();

        if (goods == null) {
            System.out.println("Телега пуста");
            return;
        }

        String oldQuality = goods.getQuality().getTitle();
        goods.spoil();

        System.out.println(goods.getType().getTitle() + ": " + oldQuality + " -> " + goods.getQuality().getTitle());
    }
}
