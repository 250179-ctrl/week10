package problem_6;

class DigitalProduct extends TaxableProduct {
    String url;
    DigitalProduct(String n, double p, String u) {
        super(n, p);
        url = u;
    }
    public void Print() {
        double tax = calculateTax();
        System.out.println(name + " $" + price +
                " Tax: " + tax +
                " Total: " + (price + tax) +
                " URL: " + url);
    }

}
