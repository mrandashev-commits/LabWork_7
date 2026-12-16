package events;

import models.Trader;

public abstract class Event {
    private final String title;

    public Event(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public abstract void apply(Trader trader);
}

