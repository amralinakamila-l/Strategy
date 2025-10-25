package context;

import models.Order;
import strategy.PricingStrategy;

public class OrderContext {
    private PricingStrategy strategy;

    public OrderContext(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculatePrice(Order order) {
        return strategy.calculatePrice(order);
    }
}

