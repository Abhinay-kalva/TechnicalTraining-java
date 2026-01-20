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

// Rectangle class
class Rectangle extends Figure {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }
}

// Square class
class Square extends Figure {
    double side;

    Square(double side) {
        this.side = side;
    }

    public double area() {
        return side * side;
    }

    public double perimeter() {
        return 4 * side;
    }
}

// Triangle class
class Triangle extends Figure {
    double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double perimeter() {
        return a + b + c;
    }

    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

// Circle class
class Circle extends Figure {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        new Rectangle(5, 4).show("Rectangle");
        new Square(3).show("Square");
        new Circle(4).show("Circle");
        new Triangle(3, 4, 5).show("Triangle");
    }
}

//
class BankAccount:
    def __init__(self, account_number, holder_name, balance=0):
        self.account_number = account_number
        self.holder_name = holder_name
        self.balance = balance

    def credit(self, amount):
        if amount > 0:
            self.balance += amount
            print(f"₹{amount} credited. New balance: ₹{self.balance}")
        else:
            print("Invalid credit amount")

    def debit(self, amount):
        if amount <= self.balance and amount > 0:
            self.balance -= amount
            print(f"₹{amount} debited. New balance: ₹{self.balance}")
        else:
            print("Insufficient balance or invalid amount")

    def transfer(self, target_account, amount):
        if amount <= self.balance and amount > 0:
            self.balance -= amount
            target_account.balance += amount
            print(f"₹{amount} transferred to {target_account.holder_name}")
            print(f"Your balance: ₹{self.balance}")
        else:
            print("Transfer failed due to insufficient balance or invalid amount")

    def display_balance(self):
        print(f"Account Balance of {self.holder_name}: ₹{self.balance}")


# Example usage
account1 = BankAccount(101, "Alice", 5000)
account2 = BankAccount(102, "Bob", 3000)

account1.credit(1000)
account1.debit(2000)
account1.transfer(account2, 1500)

account1.display_balance()
account2.display_balance()
