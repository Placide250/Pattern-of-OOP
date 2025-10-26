public class HalloweenDiscount implements DiscountStrategy {


    public double applyDiscount(double price) {
        double discountRate = 0.25;
        return price - (price * discountRate);
    }
}
