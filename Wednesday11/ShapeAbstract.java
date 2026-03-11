package Wednesday11;

// Abstract class
abstract class Shape {

    // abstract method
    abstract void area();
}

// Circle class
class Circle extends Shape {
    double radius = 5;

    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

// Rectangle class
class Rectangle extends Shape {
    int length = 10;
    int width = 5;

    void area() {
        int result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}

// Main class
public class ShapeAbstract {

    public static void main(String[] args) {

        Circle c = new Circle();
        c.area();

        Rectangle r = new Rectangle();
        r.area();
    }
}
