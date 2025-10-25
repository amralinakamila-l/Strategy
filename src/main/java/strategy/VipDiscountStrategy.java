package strategy;

import models.Order;

public class VipDiscountStrategy implements PricingStrategy {
    private final double discount;

    public VipDiscountStrategy(double discount) {
        this.discount = discount;
    }

    @Override
    public double calculatePrice(Order order) {
        return order.getTotal() * (1 - discount);
    }
}


