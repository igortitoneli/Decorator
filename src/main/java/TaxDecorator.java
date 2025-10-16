public class TaxDecorator extends PriceDecorator {
    private final double taxRate;

    public TaxDecorator(PriceCalculator calculator, double taxRate) {
        super(calculator);
        this.taxRate = taxRate;
    }

    public double calculate(double basePrice) {
        double price = calculator.calculate(basePrice);
        return price + (price * taxRate);
    }
}
