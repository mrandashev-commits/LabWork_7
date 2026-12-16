package model;

public enum GoodsType {
    MEAT("Мясо", 1.2),
    DRIED_FRUIT("Сухофрукты", 1.1),
    GRAIN("Зерно", 0.9),
    FLOUR("Мука", 1.0),
    FABRICS("Ткани", 1.3),
    DYE("Краска", 1.25);

    private final String title;
    private final double priceFactor;

    GoodsType(String title, double priceFactor) {
        this.title = title;
        this.priceFactor = priceFactor;
    }

    public String getTitle() {
        return title;
    }

    public double getPriceFactor() {
        return priceFactor;
    }
}
