
public class BankAccount {

    private int accountnumber;
    private String holdername;
    private double balance;

    public BankAccount(int accountnumber, String holdername, double balance) {
        this.accountnumber = accountnumber;
        this.holdername = holdername;
        this.balance = balance;
    }

    public void credit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " credited. New balance: ₹" + balance);
        } else {
            System.out.println("Invalid credit amount");
        }
    }
    public void debit(double amount){
        if(amount >0 && amount<=balance){
            balance -=  amount;
             System.out.println("₹" + amount + " debited. New balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance or  invalid amount");
        }
    }
}
