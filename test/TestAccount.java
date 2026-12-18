import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestAccount {

    @Test
    public void testThatTheBalanceIsZero() {
        Account account = new Account();

        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatYouCanCreatePin() {
        Account account = new Account();

        account.setPin("1234");

        assertTrue(account.validatePin("1234"));
    }

    @Test
    public void testThatYouCannotCreateInvalidPin() {
        Account account = new Account();

        assertThrows(IllegalArgumentException.class,
                () -> account.setPin("123"));
    }

    @Test
    public void testThatYouCanValidatePin() {
        Account account = new Account();
        account.setPin("1234");

        assertTrue(account.validatePin("1234"));
    }

    @Test
    public void testThatWrongPinIsRejected() {
        Account account = new Account();
        account.setPin("1234");

        assertFalse(account.validatePin("5678"));
    }

    @Test
    public void testThatWhen5kIsDepositedBalanceIs5k() {
        Account account = new Account();
        account.setPin("1234");

        assertEquals(5_000, account.deposit(5_000, "1234"));
    }

    @Test
    public void testThatWhen2kIsWithdrawnBalanceIs3k() {
        Account account = new Account();
        account.setPin("1234");

        account.deposit(5_000, "1234");

        assertEquals(2_000, account.withdraw(3_000, "1234"));
    }

    @Test
    public void testThatYouCannotWithdrawMoreThanYourBalance() {
        Account account = new Account();
        account.setPin("1234");

        account.deposit(4_000, "1234");

        assertEquals(4_000, account.withdraw(5_000, "1234"));
    }

    @Test
    public void testThatYouCannotDepositWithWrongPin() {
        Account account = new Account();
        account.setPin("1234");

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(5_000, "5678"));
    }

    @Test
    public void testThatYouCannotWithdrawWithWrongPin() {
        Account account = new Account();
        account.setPin("1234");
        account.deposit(5_000, "1234");

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(2_000, "5678"));
    }

    @Test
    public void testThatYouCanCheckBalanceWithPin() {
        Account account = new Account();
        account.setPin("1234");
        account.deposit(5_000, "1234");

        assertEquals(5_000, account.checkBalance("1234"));
    }

    @Test
    public void testThatYouCanChangePin() {
        Account account = new Account();
        account.setPin("1234");

        account.changePin("1234", "5678");

        assertTrue(account.validatePin("5678"));
        assertFalse(account.validatePin("1234"));
    }

}
