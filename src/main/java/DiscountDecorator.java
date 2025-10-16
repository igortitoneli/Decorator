public class DiscountDecorator extends PriceDecorator {
    private final double discount; // ex: 0.10 para 10%

    public DiscountDecorator(PriceCalculator calculator, double discount) {
        super(calculator);
        this.discount = discount;
    }

    public double calculate(double basePrice) {
        double price = calculator.calculate(basePrice);
        return price - (price * discount);
    }
}
