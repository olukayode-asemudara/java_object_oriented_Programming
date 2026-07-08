package bankApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    public void setup() {
        account = new Account("100000001","Olukayode", "Asemudara", "1234");
    }

    @Test
    public void testDeposit200BalanceShouldBe200() {
        account.deposit(200);
        assertEquals(200.0, account.getBalance("1234"));
    }

    @Test
    public void testDepositNegativeAmountBalanceShouldRemainZero() {
        account.deposit(-200);
        assertEquals(0.0, account.getBalance("1234"));
    }

    @Test
    public void testWithdrawFromEmptyAccountBalanceShouldRemainZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(200, "1234"));

        assertEquals("insufficient funds", exception.getMessage());
        assertEquals(0.0, account.getBalance("1234"));
    }

    @Test
    public void testWithdrawAmountLessThanBalance() {
        account.deposit(500);
        account.withdraw(200, "1234");

        assertEquals(300.0, account.getBalance("1234"));
    }

    @Test
    public void testWithdrawAmountGreaterThanBalanceWithCorrectPasswordCredentials() {
        account.deposit(500);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(700, "1234"));

        assertEquals("insufficient funds", exception.getMessage());
        assertEquals(500.0, account.getBalance("1234"));
    }

    @Test
    public void testWithdrawWithShortPasswordThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(100, "123"));

        assertEquals("password too short", exception.getMessage());
    }

    @Test
    public void testWithdrawWithAlphaNumericPasswordThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(100, "12ab"));

        assertEquals("password must contain only digits", exception.getMessage());
    }

    @Test
    public void testThatICanWithdrawWithoutProvidingPassword() {
        account.deposit(500);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> account.withdraw(100, ""));

        assertEquals("password field is empty", exception.getMessage());
        assertEquals(500.0, account.getBalance("1234"));
    }
}