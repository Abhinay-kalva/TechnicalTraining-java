public class User{
    protected int id;
    protected String name;
    protected String role;
    public User(int id,String name,String role) {
        this.id =id;
        this.name=name;
        this.role =role;
    }
    public void display() {
        System.out.println("ID="+ id);
        System.out.println("Name="+ name);
        System.out.println("Role="+ role);
        System.err.println();
    }
    public static void main(String[] args) {

    }
}