
class car {

    String model;
    int fuel;

    car(String model, int fuel) {
        this.model = model;
        this.fuel = fuel;
    }

    @Override
    public String toString() {
        return "name :" + model + "\nfuel : " + fuel;
    }

    public static void main(String[] args) {
        car c = new car("toyota", 200);
        System.out.println(c);
        run(c);
        System.out.println(c);

    }

    static void run(car c) {
        c.fuel--;
    }
}
//
write a program to find the area and peremeter 0f the shapes rectangle triangle square circle using abstract class and interface.
// Interface
interface Shape {
    double area();
    double perimeter();
}

// Abstract class
abstract class Figure implements Shape {
    void show(String name) {
        System.out.println(name);
        System.out.println("Area = " + area());
        System.out.println("Perimeter = " + perimeter());
        System.out.println();
    }
}

// Rectangle
class Rectangle extends Figure {
    double l, w;
    Rectangle(double l, double w) {
        this.l = l; this.w = w;
    }
    public double area() { return l * w; }
    public double perimeter() { return 2 * (l + w); }
}

// Square
class Square extends Figure {
    double s;
    Square(double s) { this.s = s; }
    public double area() { return s * s; }
    public double perimeter() { return 4 * s; }
}

// Circle
class Circle extends Figure {
    double r;
    Circle(double r) { this.r = r; }
    public double area() { return 3.14 * r * r; }
    public double perimeter() { return 2 * 3.14 * r; }
}

// Triangle
class Triangle extends Figure {
    double a, b, c;
    Triangle(double a, double b, double c) {
        this.a = a; this.b = b; this.c = c;
    }
    public double perimeter() { return a + b + c; }
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        new Rectangle(5, 4).show("Rectangle");
        new Square(4).show("Square");
        new Circle(3).show("Circle");
        new Triangle(3, 4, 5).show("Triangle");
    }
}
