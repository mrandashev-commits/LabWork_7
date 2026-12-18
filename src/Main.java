import events.Event;
import events.GoodsSpoiledEvent;
import events.RoadsideInnEvent;
import events.RobbersEvent;
import events.RumorTavernEvent;
import model.City;
import model.Goods;
import model.GoodsType;
import model.Trader;
import service.GoodsGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        GoodsGenerator goodsGenerator = new GoodsGenerator();

        int maxCapacity = 100 + random.nextInt(101);
        double startMoney = 500 + random.nextInt(1001);
        Trader trader = new Trader(maxCapacity, startMoney);

        List<City> cities = City.generateCities();
        if (cities == null || cities.isEmpty()) {
            cities = createFallbackCities(random);
        }

        City targetCity = cities.get(random.nextInt(cities.size()));
        trader.setTargetCity(targetCity);

        List<Event> events = createEvents(cities);

        System.out.println("=========================================================================");
        System.out.println("СТАРТ ПУТЕШЕСТВИЯ");
        System.out.printf("город назначения: %s (расстояние: %d лиг)%n",
                targetCity.getName().toLowerCase(), targetCity.getDistance());
        System.out.printf("особый спрос в городе: %s%n", formatDemandedProducts(targetCity));
        System.out.printf("телега: макс. вес %d ед. | стартовый капитал: %.2f монет%n",
                trader.getMaxCapacity(), trader.getMoney());
        System.out.println("=========================================================================");

        buyStartingGoods(trader, goodsGenerator);

        System.out.println("\n--- НАЧАЛО ПУТИ ---");
        int day = 0;

        while (true) {
            day++;
            int dailySpeed = 1 + random.nextInt(5);
            trader.setSpeed(dailySpeed);

            Event todayEvent = events.get(random.nextInt(events.size()));
            System.out.printf("день %2d | событие: %-25s | ", day, todayEvent.getTitle().toLowerCase());
            todayEvent.apply(trader);

            int newDistance = trader.getTraveledDistance() + trader.getSpeed();
            if (newDistance > trader.getTargetCity().getDistance()) {
                newDistance = trader.getTargetCity().getDistance();
            }
            trader.setTraveledDistance(newDistance);

            int remaining = trader.getTargetCity().getDistance() - trader.getTraveledDistance();

            System.out.printf("        | скорость: %d лиг | пройдено: %3d/%3d (осталось %2d) | деньги: %7.2f%n",
                    trader.getSpeed(),
                    trader.getTraveledDistance(),
                    trader.getTargetCity().getDistance(),
                    remaining,
                    trader.getMoney());

            if (trader.getTraveledDistance() >= trader.getTargetCity().getDistance()) {
                System.out.printf("%nторговец успешно добрался до города %s за %d дн.%n",
                        trader.getTargetCity().getName().toLowerCase(), day);
                break;
            }
        }

        sellAllGoods(trader, startMoney);
    }

    private static List<Event> createEvents(List<City> cities) {
        List<Event> events = new ArrayList<>();
        events.add(new RobbersEvent());
        events.add(new RoadsideInnEvent());
        events.add(new GoodsSpoiledEvent());
        events.add(new RumorTavernEvent(cities));
        return events;
    }

    private static String formatDemandedProducts(City city) {
        List<GoodsType> demanded = city.getDemandedProducts();
        if (demanded.isEmpty()) {
            return "нет";
        }
        String result = "";
        for (int i = 0; i < demanded.size(); i++) {
            if (i > 0) {
                result += ", ";
            }
            result += demanded.get(i).getTitle().toLowerCase();
        }
        return result;
    }

    private static void buyStartingGoods(Trader trader, GoodsGenerator generator) {
        System.out.println("\n--- ЗАКУПКА ТОВАРОВ НА РЫНКЕ ---");
        System.out.printf("%-15s | %-8s | %-10s | %-12s | %-15s%n",
                "ТОВАР", "КОЛ-ВО", "ОБЩИЙ ВЕС", "ЦЕНА ЗА ЕД.", "ИТОГО СТОИМОСТЬ");
        System.out.println("-------------------------------------------------------------------------");

        double currentWeight = 0;

        while (true) {
            Goods item = generator.generateGoods();
            double batchWeight = item.getWeight() * item.getQuantity();
            double batchCost = item.getPurchasePrice() * item.getQuantity();

            if (trader.getMoney() < batchCost || !trader.addGoods(item)) {
                break;
            }

            trader.setMoney(trader.getMoney() - batchCost);
            currentWeight += batchWeight;

            System.out.printf("%-15s | %-8d | %-10.1f | %-12.2f | %-15.2f%n",
                    item.getType().getTitle().toLowerCase(),
                    item.getQuantity(),
                    batchWeight,
                    item.getPurchasePrice(),
                    batchCost);
        }

        int totalUnits = 0;
        for (Goods item : trader.getCart()) {
            totalUnits += item.getQuantity();
        }
        double freeWeight = trader.getMaxCapacity() - currentWeight;
        int estimatedDays = (trader.getTargetCity().getDistance() + 2) / 3;

        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("загружено: %d шт. (%.1f / %d ед.) | свободно места: %.1f ед.%n",
                totalUnits, currentWeight, trader.getMaxCapacity(), freeWeight);
        System.out.printf("остаток денег: %.2f монет | примерное время в пути: ~%d дн.%n",
                trader.getMoney(), estimatedDays);
    }

    private static void sellAllGoods(Trader trader, double startMoney) {
        System.out.println("\n--- ПРОДАЖА ТОВАРОВ В ГОРОДЕ " + trader.getTargetCity().getName().toUpperCase() + " ---");
        if (trader.getCart().isEmpty()) {
            System.out.println("телега пуста — продавать нечего.");
        } else {
            System.out.printf("%-15s | %-8s | %-20s | %-14s%n",
                    "ТОВАР", "КОЛ-ВО", "КАЧЕСТВО", "ВЫРУЧКА");
            System.out.println("-------------------------------------------------------------------------");

            for (Goods item : trader.getCart()) {
                double sellPrice = item.calculateFinalPrice();
                if (trader.getTargetCity().getDemandedProducts().contains(item.getType())) {
                    sellPrice = sellPrice * 2;
                }
                trader.setMoney(trader.getMoney() + sellPrice);

                System.out.printf("%-15s | %-8d | %-20s | %-14.2f%n",
                        item.getType().getTitle().toLowerCase(),
                        item.getQuantity(),
                        item.getQuality().getTitle().toLowerCase(),
                        sellPrice);
            }
            System.out.println("-------------------------------------------------------------------------");
        }

        int freshCount = 0;
        int spoiledCount = 0;
        for (Goods item : trader.getCart()) {
            if (item.getQuality().getCoefficient() >= 1.0) {
                freshCount += item.getQuantity();
            } else {
                spoiledCount += item.getQuantity();
            }
        }

        double profit = trader.getMoney() - startMoney;
        String outcome = profit >= 0 ? "прибыль" : "убыток";

        System.out.println("\n=========================================================================");
        System.out.println("ИТОГИ ПОЕЗДКИ");
        System.out.printf("доехало товаров: %d шт. в норме, %d шт. испорчено%n", freshCount, spoiledCount);
        System.out.printf("было: %.2f | стало: %.2f | %s: %+.2f монет%n",
                startMoney, trader.getMoney(), outcome, profit);
        System.out.println("=========================================================================");
    }

    private static List<City> createFallbackCities(Random random) {
        List<City> list = new ArrayList<>();
        list.add(new City("Ривервуд", 50 + random.nextInt(51)));
        list.add(new City("Вайтран", 50 + random.nextInt(51)));
        list.add(new City("Солитьюд", 50 + random.nextInt(51)));
        list.add(new City("Виндхельм", 50 + random.nextInt(51)));
        list.add(new City("Маркарт", 50 + random.nextInt(51)));
        return list;
    }
}