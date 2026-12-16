package enums;

public enum Quality {
    NORMAL("нормальное", 1.2) {
        @Override
        public Quality degrade() {
            return this;
        }
    },
    SLIGHTLY_SPOILED("слегка испорчен", 0.95) {
        @Override
        public Quality degrade() {
            return this;
        }
    },
    HALF_SPOILED("половина испортилась", 0.55) {
        @Override
        public Quality degrade() {
            return this;
        }
    },
    ALMOST_RUINED("почти весь пропал", 0.25) {
        @Override
        public Quality degrade() {
            return this;
        }
    },
    RUINED("испорчен в хлам", 0.1) {
        @Override
        public Quality degrade() {
            return this;
        }
    };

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

    public abstract Quality degrade();
}


