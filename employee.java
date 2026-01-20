
class employee {

    String empid;
    String name;
    double salary;

    employee(String empid, String name, double salary) {
        this.empid = empid;
        this.name = name;
        if (salary < 30000.0) {
            this.salary = salary + (salary * 0.1);
        }
    }

    void display() {
        System.out.println("employee details :");
        System.out.println("employee id :" + empid);
        System.out.println("employee name :" + name);
        System.out.println("employee salary :" + salary);
    }

    public static void main(String[] args) {
        employee e = new employee("23bquw", "Abhinay", 20000.0);

        e.display();
    }
}
