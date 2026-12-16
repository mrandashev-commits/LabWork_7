package models;

import enums.GoodsType;
import enums.Quality;

public class Goods {
    private final GoodsType type;
    private final int weight;
    private final double basePrice;
    private Quality quality;

    public Goods(GoodsType type, int weight, double basePrice) {
        this.type = type;
        this.weight = weight;
        this.basePrice = basePrice;
        this.quality = Quality.NORMAL;
    }

    public static Goods createRandomGoods() {
        return null;
    }

    public double getFinalPrice() {
        return basePrice * quality.getCoefficient();
    }

    public void spoil() {
        this.quality = this.quality.degrade();
    }

    public GoodsType getType() {
        return type;
    }

    public int getWeight() {
        return weight;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public Quality getQuality() {
        return quality;
    }
}


