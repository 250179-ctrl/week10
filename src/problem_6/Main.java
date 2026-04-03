package problem_6;

public class Main {
    public static void main(String[] args) {
        Printable[] items = {
                new Product("Pen", 2),
                new TaxableProduct("Laptop", 1000),
                new DigitalProduct("Ebook", 50, "www.download.com"),
                new Product("Book", 10)
        };
        double totalTax = 0;
        for (Printable p : items) {
            p.Print();

            if (p instanceof Taxable) {
                totalTax += ((Taxable) p).calculateTax();
            }
        }
        System.out.println("Total tax: " + totalTax);
    }
}

