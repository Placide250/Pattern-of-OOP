public class BlackFriday implements DiscountStrategy {

    public double applyDiscount(double price) {
        double discountRate = 0.40;
        return price - (price * discountRate);
    }
}
