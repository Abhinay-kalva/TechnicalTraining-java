
class rectangle {

    int length;
    int breadth;

    rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        System.out.println("area of the rectangle is :" + length * breadth);
    }

    void perimeter() {
        System.out.println("perimeter of the rectngle is :" + 2 * (length + breadth));
    }

    public static void main(String[] args) {
        rectangle r = new rectangle(20, 30);
        r.area();
        r.perimeter();
    }
}
