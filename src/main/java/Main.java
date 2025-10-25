import context.OrderContext;
import models.Order;
import strategy.*;

public class Main {
    private static final double DISCOUNT = 0.10;

    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(2500);
        order.addItem(1800);
        order.addItem(3200);

        OrderContext context = new OrderContext(new RegularPricingStrategy());
        System.out.println("Regular customer: " + context.calculatePrice(order) + " ₸");

        context.setStrategy(new VipDiscountStrategy(DISCOUNT));
        System.out.println("VIP customer: " + context.calculatePrice(order) + " ₸");

        context.setStrategy(new CouponDiscountStrategy(1000, 5000));
        System.out.println("Customer with coupon: " + context.calculatePrice(order) + " ₸");

        context.setStrategy(new DeliveryPricingStrategy(800));
        System.out.println("With delivery: " + context.calculatePrice(order) + " ₸");
    }
}


