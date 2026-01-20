
class student {

    int id;
    int marks;
    String name;

    student(int id, int marks, String name) {
        this.id = id;
        this.marks = marks;
        this.name = name;
    }

    void display() {
        System.out.println("Student id :" + id);
        System.out.println("Student marks :" + marks);
        System.out.println("student name :" + name);
    }

    public static void main(String[] args) {
        student s1 = new student(1, 96, "Abhinay");
        student s2 = new student(2, 91, "avinash");
        student s3 = new student(3, 90, "vishnu");
        s1.display();
        s2.display();
        s3.display();
        if (s1.marks > s2.marks && s1.marks > s3.marks) {
            System.out.println("highest marks student details");
            s1.display();
        } else if (s2.marks > s3.marks && s2.marks > s1.marks) {
            System.out.println("highest marks details");
            s2.display();

        } else {
            System.out.println("highest marks details");
            s3.display();
        }
    }
}
