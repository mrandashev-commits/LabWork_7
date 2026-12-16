package enums;

public enum GoodsType {
    MEAT("мясо"),
    DRIED_FRUITS("сухофрукты"),
    GRAIN("зерно"),
    FLOUR("мука"),
    FABRICS("ткани"),
    PAINT("краска");

    private final String title;

    GoodsType(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}