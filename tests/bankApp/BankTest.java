package bankApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testng.Assert.assertNotNull;

public class BankTest {

    private Bank bank;
    private Account account;

    @BeforeEach
    public void setUp() {
        bank = new Bank("Orioke Microfinance Bank");
        account = bank.registerAccount("Adeola", "Odeku", "1234");
    }

    @Test
    public void testThatICanRegisterAccount(){
        assertNotNull(account);
        assertEquals(1, bank.getAccounts());
        assertEquals("Adeola Odeku", account.getName());
    }

    @Test
    public void testRegisteredAccountHasCorrectAccountNumber() {
        assertEquals("100000003", account.getAccountNumber());
    }

    @Test
    public void testThatICanRemoveAccountWhenIEnterAWrongAccountNumber(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->  bank.removeAccount("100000001", "4419"));
        assertEquals("Account not found", exception.getMessage());
    }

    @Test
    public void testThatICanRemoveAccountWhenIEnterAWrongAccountPIN(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->  bank.removeAccount("100000005", "4412"));
        System.out.println(account.getAccountNumber());
        assertEquals("Incorrect PIN", exception.getMessage());
    }

    @Test
    public void testThatICanFindAccountByAccountNumber(){
        bank.findAccount("100000003");
        assertEquals(account.getAccountNumber(), "100000006");
    }

    @Test
    public void testTransferIncreasesReceiverBalance(){
        Account account2 = bank.registerAccount("Olukayode", "Asemudara", "4419");
        account.deposit(10000);
        bank.transfer(account.getAccountNumber(), account2.getAccountNumber(),3000, "1234");
        assertEquals(7000, account.getBalance("1234"));
        assertEquals(3000,account2.getBalance("4419"));
    }

    @Test
    public void testTransferWithWrongPinThrowsException() {
        Account account2 = bank.registerAccount("Olukayode", "Asemudara", "4419");
        account.deposit(10000);
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bank.transfer(account.getAccountNumber(), account2.getAccountNumber(), 3000, "9999"));
        assertEquals("incorrect password", exception.getMessage());
        assertEquals(10000, account.getBalance("1234"));
        assertEquals(0, account2.getBalance("4419"));
    }
}