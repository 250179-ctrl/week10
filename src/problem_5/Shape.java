package problem_5;

public abstract class Shape {
    private  String color;

    public Shape(String color) {
        this.color = color;
    }
    public abstract double  getArea();
    public abstract double  getPerimeter();

    public void displayInfo(){
        System.out.println(getClass().getSimpleName()+" "+color+" A="+getArea()+" "+"P="+getPerimeter());

    }
}
