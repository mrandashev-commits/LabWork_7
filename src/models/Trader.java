package models;

import java.util.ArrayList;
import java.util.List;
public class Trader {
    private final int maxCapacity;
    private double money;
    private int speed;
    private int traveledDistance;
    private City targetCity;
    private boolean usedTavernRumor;
    private final List<Goods> cart = new ArrayList<>();

    public Trader(int maxCapacity, double money) {
        this.maxCapacity = maxCapacity;
        this.money = money;
    }

    public boolean addGoods(Goods goods) {
        return false;
    }

    public void removeGoods(Goods goods) {
    }

    public Goods getBestGoods() {
        return null;
    }

    public Goods getRandomGoods() {
        return null;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getTraveledDistance() {
        return traveledDistance;
    }

    public void setTraveledDistance(int traveledDistance) {
        this.traveledDistance = traveledDistance;
    }

    public City getTargetCity() {
        return targetCity;
    }

    public void setTargetCity(City targetCity) {
        this.targetCity = targetCity;
    }

    public boolean isUsedTavernRumor() {
        return usedTavernRumor;
    }

    public void setUsedTavernRumor(boolean usedTavernRumor) {
        this.usedTavernRumor = usedTavernRumor;
    }

    public List<Goods> getCart() {
        return cart;
    }
}

