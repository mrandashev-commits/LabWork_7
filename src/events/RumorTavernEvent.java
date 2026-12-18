package events;

import model.City;
import model.Goods;
import model.Trader;
import java.util.List;

public class RumorTavernEvent extends Event {
    private final List<City> cities;

    public RumorTavernEvent(List<City> cities) {
        super("Таверна со слухами");
        this.cities = cities;
    }

    private double evaluate(Trader trader, City city, int distance) {
        double revenue = 0;
        for (Goods goods : trader.getCart()) {

            double price = goods.calculateFinalPrice();

            if (city.getDemandedProducts().contains(goods.getType())) {
                price *= 2;
            }

            revenue += price;
        }

        return revenue * Math.pow(0.98, distance / 3.0);
    }

    private boolean hasDemandedGoods(Trader trader, City city) {
        for (Goods goods : trader.getCart()) {
            if (city.getDemandedProducts().contains(goods.getType())) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void apply(Trader trader) {
        if (trader.isUsedTavernRumor()) {
            System.out.println("Торговец уже менял маршрут.");
            return;
        }

        City current = trader.getTargetCity();

        int traveled = trader.getTraveledDistance();
        int remaining = Math.max(0, current.getDistance() - traveled);
        double bestValue = evaluate(trader, current, remaining);
        City bestCity = null;
        int bestDistance = remaining;

        for (City city : cities) {
            if (city.getName().equals(current.getName()) || !hasDemandedGoods(trader, city)) {
                continue;
            }

            int newDistance = (int) Math.ceil(traveled / 4.0 + city.getDistance() * 2.0 / 3.0);
            double value = evaluate(trader, city, newDistance);

            if (value > bestValue) {
                bestValue = value;
                bestCity = city;
                bestDistance = newDistance;
            }
        }

        if (bestCity != null) {
            trader.setTargetCity(bestCity.withDistance(traveled + bestDistance));
            trader.setUsedTavernRumor(true);
            System.out.println("Новый город назначения: " + bestCity.getName() + ", осталось " + bestDistance + " лиг.");
        }

        else {
            System.out.println("Текущий маршрут выгоднее. Торговец продолжает путь.");
        }
    }
}
