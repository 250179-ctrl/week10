package problem_6;

class TaxableProduct extends Product implements Taxable {

    TaxableProduct(String n, double p) {
        super(n, p);
    }
    public double calculateTax() {
        return price *taxRate;
    }
    public void Print() {
        double tax = calculateTax();
        System.out.println(name + " $" + price +
                " Tax: " + tax +
                " Total: " + (price + tax));
    }
}
