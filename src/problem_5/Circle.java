package problem_5;

public class Circle extends Shape{
    double r;

    public Circle(String color, double r) {
        super(color);
        this.r = r;
    }

    @Override
    public double getArea() {
        return Math.PI*r*r;
    }

    @Override
    public double getPerimeter() {
        return 2*Math.PI*r;
    }
}
