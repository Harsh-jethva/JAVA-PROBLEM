
class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String msg) {
        super(msg);
    }
}

class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

class Bank {
    private double balance;

    Bank(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive!");
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);
    }

    
    public void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdraw amount must be positive!");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance!");
        }
        balance -= amount;
        System.out.println("Withdrew: " + amount + " | Balance: " + balance);
    }
}

public class BankTest {
    public static void main(String[] args) {
        Bank acc = new Bank(5000); // initial balance

        try {
            acc.deposit(1000);   // valid deposit
            acc.withdraw(2000);  // valid withdraw
            acc.withdraw(6000);  // will throw InsufficientFundsException
            acc.deposit(-500);   // will throw InvalidTransactionException
        } 
        catch (InvalidTransactionException e) {
            System.out.println("Error: " + e.getMessage());
        } 
        catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
