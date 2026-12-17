package model;

public class Goods {
    private final GoodsType type;
    private final double weight;
    private final double purchasePrice;
    private int quantity;
    private Quality quality;

    public Goods(GoodsType type, double weight, double purchasePrice, int quantity, Quality quality) {
        this.type = type;
        this.weight = weight;
        this.purchasePrice = purchasePrice;

        this.quantity = quantity;
        if (quality == null) {
            this.quality = Quality.NORMAL;
        } else {
            this.quality = quality;
        }
    }

    public GoodsType getType() {
        return type;
    }

    public double getWeight() {
        return weight;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public Quality getQuality() {
        return quality;
    }

    public void setQuality(Quality quality) {
        if (quality != null) {
            this.quality = quality;
        }
    }

    public void spoil() {
        this.quality = this.quality.nextSpoiled();
    }

    public double calculateFinalPrice() {
        return purchasePrice  * quantity * type.getPriceFactor() * quality.getCoefficient();
    }

    @Override
    public String toString() {
        return type.getTitle()
                + " (" + quantity + " шт., вес " + weight
                + ", качество " + quality.getTitle()
                + ", цена " + calculateFinalPrice() + ")";
    }
}
