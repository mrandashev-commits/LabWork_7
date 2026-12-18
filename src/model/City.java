package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class City {
    private final String name;
    private final int distance;
    private final List<GoodsType> demandedProducts = new ArrayList<>();

    public City(String name, int distance) {
        this.name = name;
        this.distance = distance;

        List<GoodsType> types = new ArrayList<>(Arrays.asList(GoodsType.values()));
        Collections.shuffle(types);

        int count = 1 + new Random().nextInt(3);

        for (int i = 0; i < count; i++) {
            demandedProducts.add(types.get(i));
        }
    }

    private City(String name, int distance, List<GoodsType> products) {
        this.name = name;
        this.distance = distance;
        demandedProducts.addAll(products);
    }

    public City withDistance(int distance) {
        return new City(name, distance, demandedProducts);
    }

    public static List<City> generateCities() {
        Random random = new Random();
        List<City> cities = new ArrayList<>();
        cities.add(new City("Ривервуд", 50 + random.nextInt(51)));
        cities.add(new City("Вайтран", 50 + random.nextInt(51)));
        cities.add(new City("Солитьюд", 50 + random.nextInt(51)));
        cities.add(new City("Виндхельм", 50 + random.nextInt(51)));
        cities.add(new City("Маркарт", 50 + random.nextInt(51)));
        cities.add(new City("Рифтен", 50 + random.nextInt(51)));
        return cities;
    }


    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public List<GoodsType> getDemandedProducts() {
        return demandedProducts;
    }
}