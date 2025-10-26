public class FestiveSeasonDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        double discountRate = 0.30;
        return price - (price * discountRate);
    }
}
