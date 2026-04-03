package problem_5;

public class Main {
    public static void main(String[] args) {
        Shape[] s = {
                new Circle("Red", 2),
                new Rectangle("Blue", 3, 4),
                new Triangle("Green", 3, 4, 5),
                new Circle("Black", 1),
                new Rectangle("White", 2, 5),
                new Triangle("Yellow", 5, 5, 6)
        };
        double total = 0;
        Shape max = s[0];
        for(Shape x : s) {
            x.displayInfo();
            total += x.getArea();
            if (x.getArea() > max.getArea()) {
                max = x;
            }
        }
        System.out.println("Max:" + max.getClass().getSimpleName());
        System.out.println("Total:" + total);
    }
}
