@FunctionalInterface
public interface Discount {
    double apply(double originalAmount);
}
