package problem_5;
class Rectangle extends Shape {
    double w, h;

    Rectangle(String c, double w, double h) {
        super(c);
        this.w = w;
        this.h = h;
    }
    public double getArea() {
        return w * h;
    }
    public double getPerimeter() {
        return 2 * (w + h);
    }
}
