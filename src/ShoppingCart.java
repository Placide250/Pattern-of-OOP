public class ShoppingCart {

    private DiscountStrategy discountStrategy; //not to be accessible within other classes
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalPrice(double price) {
        if (discountStrategy != null) {
            return discountStrategy.applyDiscount(price); //polymorphism(because it will return any of the discount prices calculated)
        } else {
            return price;
        }
    }
}

