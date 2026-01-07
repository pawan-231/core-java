

class BadBankAccount {
    public double b; // bad: public field, Unclear name

    // bad: deposit method does not validate input
    public void deposit(double a) {
        b += a;
        System.out.println("Deposited: " + a);
    }

    // bad: withdraw method allows negative balance, Unclear name
    public void withdraw(double a) {
        b -= a;
        System.out.println("Withdrawn: " + a);
    }

    // bad: balance method uses Unclear name and prints directly
    public void getBal() {
        System.out.println("Balance: " + b);
    }
}


class GoodBankAccount {
    private double balance;

    public GoodBankAccount(double initialBalance) {
        if (initialBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

    // deposit method with validation
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // withdraw method with validation
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance. Withdraw failed.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    // getter method, does not print directly
    public double getBalance() {
        return balance;
    }
}

// Main class to demonstrate both
public class CleanCodeDemo {
    public static void main(String[] args) {
        // --- Bad BankAccount ---
        BadBankAccount badAccount = new BadBankAccount();
        badAccount.b = 100; // public access
        badAccount.deposit(50);
        badAccount.withdraw(200); // negative balance allowed
        badAccount.getBal();

        System.out.println("-------------");

        // --- Good BankAccount ---
        GoodBankAccount goodAccount = new GoodBankAccount(100);
        goodAccount.deposit(50);
        goodAccount.withdraw(200); // will warn insufficient balance
        System.out.println("Balance: " + goodAccount.getBalance());
    }
}
