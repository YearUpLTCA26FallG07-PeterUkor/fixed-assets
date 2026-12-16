package com.pluralsight;

public class CreditCard implements Valuable {
    private String cardNumber;
    private double balance; // how much is owed
    private double creditLimit;

    public CreditCard(String cardNumber, double balance, double creditLimit, double annualPercentageRate) {
        this.cardNumber = cardNumber;
        this.balance = balance;
        this.creditLimit = creditLimit;
    }

    // charge adds to what is owed, declined if it goes over the credit limit
    public void charge(double amount) {
        if (balance + amount > creditLimit) {
            System.out.println("!!! Charge declined - over credit limit !!!");
            return;
        }
        balance += amount;
    }

    // pay lowers what is owed, declined if it is more than the balance
    public void pay(double amount) {
        if (amount > balance) {
            System.out.println("!!! Payment declined - more than what is owed !!!");
            return;
        }
        balance -= amount;
    }

    // money owed is debt, so it lowers the portfolio total
    @Override
    public double getValue() {
        return 0 - balance;
    }
}
