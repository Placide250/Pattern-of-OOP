public class BlackFriday implements DiscountStrategy { //inheritance
    public double applyDiscount(double price) {
        double discountRate = 0.40;
        return price - (price * discountRate);
    }
}
