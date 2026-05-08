package s3;

class BankAccount {
  private String ownerName;
  private double balance;

 public BankAccount(String ownerName, double balance) {
    this.ownerName = ownerName;
    this.balance = balance;
 }
 public void deposit(double amount) {
  balance = balance + amount; 
  }
public void withdraw(double amount) {
  if (balance >= amount) {
   balance = balance - amount;
 }
    }
public double getBalance() {
        return balance;  }

  public String getOwnerName() {
        return ownerName;   }

  public void setOwnerName(String name) {
        ownerName = name;  }

  public void setBalance(double balance) {
        this.balance = balance;  }

  public String toString() {
        return "Owner: " + ownerName + " Balance: " + balance;
    }
}

public class TestBankAccount {
   public static void main(String[] args) {
   BankAccount b1 = new BankAccount("unknown", 18000);

   b1.deposit(1000);
   b1.withdraw(300);

   b1.setOwnerName("Maram");
   b1.setBalance(7000);
          System.out.println(b1);
    }
}