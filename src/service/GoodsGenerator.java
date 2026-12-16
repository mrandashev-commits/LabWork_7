package service;

import model.Goods;
import model.GoodsType;
import model.Quality;

import java.util.Random;

public class GoodsGenerator {
    private final Random random = new Random();

    public Goods generateGoods() {
        GoodsType[] types = GoodsType.values();
        GoodsType type = types[random.nextInt(types.length)];

        double weight = 1.0 + random.nextInt(5);
        double purchasePrice = 10.0 + random.nextInt(41);
        int quantity = 1 + random.nextInt(5);
        Quality quality = Quality.NORMAL;

        return new Goods(type, weight, purchasePrice, quantity, quality);
    }

    public double calculateFinalPrice(Goods goods) {
        if (goods == null) {
            return 0.0;
        }
        return goods.calculateFinalPrice();
    }
}
