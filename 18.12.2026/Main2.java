package polymorphism;

class BankAccount {

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}


class SavingsAccount extends BankAccount {

    SavingsAccount(int id, double balance) {
        super(id, balance);
    }

    
    public double withdraw(double amount) {

        if (balance - amount >= 5000) {
            balance = balance - amount;
        }
        else {
            System.out.println("Minimum balance of 5000 must be maintained");
        }

        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int id, double balance) {
        super(id, balance);
    }

    public double withdraw(double amount) {

        if (amount <= balance + 50000) {
            balance = balance - amount;
        }
        else {
            System.out.println("Overdraft limit exceeded");
        }

        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int id, double balance) {
        super(id, balance);
    }

    public double withdraw(double amount) {

        if (amount <= balance + 2000) {
            balance = balance - amount;
        }
        else {
            System.out.println("Additional withdrawal limit exceeded");
        }

        return balance;
    }
}

public class Main2 {

    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(5000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior Citizen Balance: " + b.withdraw(16000));
    }
}