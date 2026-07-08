package bankApp;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private static int nextAccountNumber = 100000001;
    private String name;
    private List<Account> accounts;

    public Bank(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public Account registerAccount(String firstName, String lastName, String pin) {
        String accountNumber = String.valueOf(nextAccountNumber++);
        Account account = new Account(accountNumber, firstName, lastName, pin);
        accounts.add(account);
        return account;
    }

    public Account findAccount(String accountNumber){
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public String getName(){
        return name;
    }

    public int getAccounts(){
        return accounts.size();
    }

    public void removeAccount(String accountNumber, String pin){
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        if (!account.validatePin(pin)) {
            throw new IllegalArgumentException("Incorrect PIN");
        }
        accounts.remove(account);
    }

    public void transfer(String senderAccountNumber, String receiverAccountNumber, double amount, String pin) {
        Account sender = findAccount(senderAccountNumber);
        Account receiver = findAccount(receiverAccountNumber);
        if (sender == null) {
            throw new IllegalArgumentException("Sender account not found");
        }
        if (receiver == null) {
            throw new IllegalArgumentException("Receiver account not found");
        }
        sender.withdraw(amount, pin);
        receiver.deposit(amount);
    }
}