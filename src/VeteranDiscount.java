public class VeteranDiscount implements DiscountStrategy {

    public double applyDiscount(double price) {
        double discountRate = 0.20;
        return price - (price * discountRate);
    }
}
