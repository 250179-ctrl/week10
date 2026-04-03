package problem_5;

class Triangle extends Shape {
    double a, b, c;

    Triangle(String col, double a, double b, double c) {
        super(col);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s *(s - a)*(s - b)*(s - c));
    }
}
