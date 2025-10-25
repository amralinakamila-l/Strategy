package strategy;

import models.Order;

public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(Order order) {
        return order.getTotal();
    }
}
