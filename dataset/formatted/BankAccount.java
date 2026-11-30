public class BankAccount {
  private double balance;

  public BankAccount(double initial) {
    balance = initial;
  }

  public void deposit(double amt) {
    if (amt <= 0) {
      return;
    }
    balance += amt;
  }

  public boolean withdraw(double amt) {
    if (amt <= 0 || amt > balance) {
      return false;
    }
    balance -= amt;
    return true;
  }

  public double getBalance() {
    return balance;
  }
}