package strategy;

import models.Order;

public class DeliveryPricingStrategy implements PricingStrategy {
    private final double deliveryFee;

    public DeliveryPricingStrategy(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    @Override
    public double calculatePrice(Order order) {
        return order.getTotal() + deliveryFee;
    }
}

