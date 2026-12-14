class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds");
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + " - Balance: " + balance);
    }
}

public class BankMain {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount();
        a1.accountNumber = 1001;
        a1.accountHolder = "Fareeth";
        a1.balance = 5000;

        BankAccount a2 = new BankAccount();
        a2.accountNumber = 1002;
        a2.accountHolder = "Nijam";
        a2.balance = 10000;

        a1.deposit(2000);
        a1.withdraw(1500);
        a1.displayBalance();
        System.out.println("-------------");

        a2.deposit(3000);
        a2.withdraw(20000);   // Withdrawal fails because the amount exceeds the balance
        a2.displayBalance();
    }
}