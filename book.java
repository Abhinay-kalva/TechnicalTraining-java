
class book {

    String title;
    int price;

    book(String title, int price) {
        this.title = title;
        this.price = price;
    }

    void display() {
        System.out.println("book details :");
        System.out.println("book name:" + title);
        System.out.println("book price" + price);
    }

    public static void main(String[] args) {
        book b1 = new book("game of thrones", 2000);
        book b2 = new book("harry potter", 1000);
        book b3 = new book("a song of ice and fire", 2300);
        if (b1.price > b2.price && b1.price > b3.price) {
            System.out.println("highest price student details");
            b1.display();
        } else if (b2.price > b3.price && b2.price > b1.price) {
            System.out.println("highest price details");
            b2.display();

        } else {
            System.out.println("highest price details");
            b3.display();
        }
    }

}
