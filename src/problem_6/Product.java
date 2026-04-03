package problem_6;

class Product implements Printable {
    String name;
    double price;
    Product(String n, double p) {
        name = n;
        price = p;
    }
    public void Print() {
        System.out.println(name + " $" + price);
    }

}