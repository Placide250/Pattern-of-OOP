public class ShoppingCart {

    private DiscountStrategy discountStrategy;
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalPrice(double price) {
        if (discountStrategy != null) {
            return discountStrategy.applyDiscount(price);
        } else {
            return price;
        }
    }
}

