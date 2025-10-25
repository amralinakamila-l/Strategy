package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final List<Double> items = new ArrayList<>();

    public void addItem(double price) {
        items.add(price);
    }

    public List<Double> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotal() {
        return items.stream().mapToDouble(Double::doubleValue).sum();
    }
}

