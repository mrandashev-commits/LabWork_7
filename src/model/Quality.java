package model;

public enum Quality {

    NORMAL("нормальное", 1.2),
    SLIGHTLY_SPOILED("слегка испорчен", 0.95),
    HALF_SPOILED("половина испортилась", 0.55),
    ALMOST_GONE("почти весь пропал", 0.25),
    RUINED("испорчен в хлам", 0.1);

    private final String title;
    private final double coefficient;

    Quality(String title, double coefficient) {
        this.title = title;
        this.coefficient = coefficient;
    }

    public String getTitle() {
        return title;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public Quality nextSpoiled() {
        Quality[] all = Quality.values();
        int nextIndex = this.ordinal() + 1;
        if (nextIndex >= all.length) {
            return this;
        }
        return all[nextIndex];
    }
}
