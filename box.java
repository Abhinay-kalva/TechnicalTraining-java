
class box {

    int length;
    int breadth;
    int width;

    box(int length, int breadth, int width) {
        this.length = length;
        this.breadth = breadth;
        this.width = width;
    }

    public static void main(String[] args) {
        box b1 = new box(10, 20, 30);
        box b2 = new box(15, 10, 5);
        int a = volume(b1);
        int b = volume(b2);
        if (a > b) {
            System.out.println("box 1 volume is greater than box2");
        } else {
            System.out.println("box 2 volume is greater than box1");
        }
    }

    static int volume(box b) {
        System.out.println("volume is" + (b.length * b.breadth * b.width));
        return (b.length * b.breadth * b.width);
    }
}
