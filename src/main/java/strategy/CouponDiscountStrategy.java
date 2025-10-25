package strategy;

import models.Order;

public class CouponDiscountStrategy implements PricingStrategy {
    private final double discountAmount;
    private final double minTotal;

    public CouponDiscountStrategy(double discountAmount, double minTotal) {
        this.discountAmount = discountAmount;
        this.minTotal = minTotal;
    }

    @Override
    public double calculatePrice(Order order) {
        double total = order.getTotal();
        if (total >= minTotal) {
            return total - discountAmount;
        }
        return total;
    }
}

