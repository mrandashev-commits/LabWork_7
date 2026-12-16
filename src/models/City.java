package models;

import enums.GoodsType;
import java.util.ArrayList;
import java.util.List;

public class City {
    private final String name;
    private final int distance;
    private final List<GoodsType> demandedProducts = new ArrayList<>();

    public City(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }

    public static List<City> generateCities() {
        return new ArrayList<>();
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



