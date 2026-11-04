import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Function;

@FunctionalInterface
interface Discount {
    double apply(double price);
}

public class Main {
    public static void main(String[] args) {
        Predicate<Double> validPrice = price -> price > 0;
        Discount discount = price -> price * 0.80;
        Function<Double, Double> addTax = price -> price * 1.10;
        Consumer<String> print = System.out::println;

        double price = 200;
        if (validPrice.test(price)) {
            double discounted = discount.apply(price);
            double finalPrice = addTax.apply(discounted);
            print.accept("Original Price: " + price);
            print.accept("After Discount: " + discounted);
            print.accept("Final Price: " + finalPrice);
        } else {
            print.accept("Invalid price!");
        }
    }
}
