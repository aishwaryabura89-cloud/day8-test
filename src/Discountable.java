
public interface Discountable {

    double discountPercent();

    default double applyDiscount(double price) {
        return price * (1 - discountPercent() / 100.0);
    }
}


