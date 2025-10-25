package strategy;

import models.Order;

public interface PricingStrategy {
    double calculatePrice(Order order);
}

