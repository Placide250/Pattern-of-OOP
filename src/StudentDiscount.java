public class StudentDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        double discountRate = 0.15;
        return price - (price * discountRate);
    }
}
