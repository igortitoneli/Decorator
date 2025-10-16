import org.junit.Test;

public class PriceCalculatorTest {

    @Test
    public void mayAddTax() {
        PriceCalculator priceCalculator = new BasePriceCalculator();
        priceCalculator = new TaxDecorator(priceCalculator, 0.15);
        assert priceCalculator.calculate(100) == 115;
    }
    @Test
    public void mayAddDiscount() {
        PriceCalculator priceCalculator = new BasePriceCalculator();
        priceCalculator = new DiscountDecorator(priceCalculator, 0.50);
        assert priceCalculator.calculate(100) == 50;
    }
    @Test
    public void mayAddDiscountAndTax() {
        PriceCalculator priceCalculator = new BasePriceCalculator();
        priceCalculator = new DiscountDecorator(priceCalculator, 0.50);
        priceCalculator = new TaxDecorator(priceCalculator, 0.10);
        assert priceCalculator.calculate(100) == 55;
    }
}
