import model.City;
import model.Goods;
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

        System.out.println("=========================================================================");
        System.out.println("СТАРТ ПУТЕШЕСТВИЯ");
        System.out.printf("город назначения: %s (расстояние: %d лиг)%n",
                targetCity.getName().toLowerCase(), targetCity.getDistance());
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

            int newDistance = trader.getTraveledDistance() + trader.getSpeed();
            if (newDistance > trader.getTargetCity().getDistance()) {
                newDistance = trader.getTargetCity().getDistance();
            }
            trader.setTraveledDistance(newDistance);

            int remaining = trader.getTargetCity().getDistance() - trader.getTraveledDistance();

            System.out.printf("день %2d | событие: %-22s | скорость: %d лиг | пройдено: %3d/%3d (осталось %2d) | деньги: %7.2f%n",
                    day,
                    "обычный день",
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

            if (trader.getMoney() < batchCost || currentWeight + batchWeight > trader.getMaxCapacity()) {
                break;
            }

            trader.setMoney(trader.getMoney() - batchCost);
            currentWeight += batchWeight;
            trader.getCart().add(item);

            System.out.printf("%-15s | %-8d | %-10.1f | %-12.2f | %-15.2f%n",
                    item.getType().getTitle().toLowerCase(),
                    item.getQuantity(),
                    batchWeight,
                    item.getPurchasePrice(),
                    batchCost);
        }

        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("загружено: %.1f / %d ед. | остаток денег на руках: %.2f монет%n",
                currentWeight, trader.getMaxCapacity(), trader.getMoney());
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

        double profit = trader.getMoney() - startMoney;
        System.out.println("\n=========================================================================");
        System.out.println("ИТОГИ ПОЕЗДКИ");
        System.out.printf("было: %.2f | стало: %.2f | результат: %+.2f монет%n",
                startMoney, trader.getMoney(), profit);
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



