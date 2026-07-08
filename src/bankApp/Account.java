package bankApp;

public class Account {

//    private static int nextAccountNumber = 100000001;
    private double balance;
    private String name;
    private String pin;
    private String accountNumber;

    public Account(String accountNumber, String firstName, String lastName, String pin) {
        this.name = firstName + " " + lastName;
        this.pin = pin;
        this.accountNumber = accountNumber;
    }

//    public String generateAccountNumber() {
//        return String.valueOf(nextAccountNumber++);
//    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance(String pin) {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    public void withdraw(double amount, String pin) {
        if (pin == null || pin.isBlank())
            throw new IllegalArgumentException("password field is empty");
        if (pin.length() < 4)
            throw new IllegalArgumentException("password too short");
        if (!pin.matches("\\d+"))
            throw new IllegalArgumentException("password must contain only digits");
        if (!this.pin.equals(pin))
            throw new IllegalArgumentException("incorrect password");
        if (amount <= 0)
            throw new IllegalArgumentException("invalid withdrawal amount");
        if (amount > balance)
            throw new IllegalArgumentException("insufficient funds");
        balance -= amount;
    }
}