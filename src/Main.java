
public class Main {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart(); //object

        double price = 100.0;


        cart.setDiscountStrategy(new StudentDiscount()); //same interface, different objects
        System.out.println("Student Price: $" + cart.calculateFinalPrice(price));


        cart.setDiscountStrategy(new VeteranDiscount());
        System.out.println("Veteran Price: $" + cart.calculateFinalPrice(price));


        cart.setDiscountStrategy(new HalloweenDiscount());
        System.out.println("Halloween Price: $" + cart.calculateFinalPrice(price));

        cart.setDiscountStrategy(new BlackFriday());
        System.out.println("Black Friday Price: $" + cart.calculateFinalPrice(price));

        cart.setDiscountStrategy(new FestiveSeasonDiscount());
        System.out.println("Festive Season Price: $" + cart.calculateFinalPrice(price));
    }
}
