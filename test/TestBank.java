import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestBank {
    private static final String PHONE = "08012345678";
    private static final String OTHER_PHONE = "09087654321";

    private Bank bank;
    private String accountNumber;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        accountNumber = bank.createAccount(PHONE, "1234");
    }

    @Test
    public void testThatBankStartsWithNoAccounts() {
        assertEquals(0, new Bank().getNumberOfAccounts());
    }

    @Test
    public void testThatYouCanCreateAccount() {
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountNumberIsPhoneNumberWithoutFirstZero() {
        assertEquals("8012345678", accountNumber);
    }

    @Test
    public void testThatAccountNumberIsTenDigits() {
        assertEquals(10, accountNumber.length());
    }

    @Test
    public void testThatYouCanCreateMoreThanOneAccount() {
        bank.createAccount(OTHER_PHONE, "5678");

        assertEquals(2, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatYouCannotCreateTwoAccountsWithSamePhoneNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount(PHONE, "5678"));
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatYouCannotCreateAccountWithInvalidPin() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount(OTHER_PHONE, "12"));
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatYouCannotCreateAccountWithShortPhoneNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("0801234", "1234"));
    }

    @Test
    public void testThatYouCannotCreateAccountWithLettersInPhoneNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("0801234abcd", "1234"));
    }

    @Test
    public void testThatPhoneNumberMustStartWithZero() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("18012345678", "1234"));
    }

    @Test
    public void testThatYouCanDepositIntoAccount() {
        assertEquals(5_000, bank.deposit(accountNumber, 5_000, "1234"));
    }

    @Test
    public void testThatYouCannotDepositWithWrongPin() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.deposit(accountNumber, 5_000, "0000"));
    }

    @Test
    public void testThatYouCanWithdrawFromAccount() {
        bank.deposit(accountNumber, 5_000, "1234");

        assertEquals(2_000, bank.withdraw(accountNumber, 3_000, "1234"));
    }

    @Test
    public void testThatYouCannotWithdrawMoreThanBalance() {
        bank.deposit(accountNumber, 4_000, "1234");

        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw(accountNumber, 5_000, "1234"));
        assertEquals(4_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatYouCannotWithdrawWithWrongPin() {
        bank.deposit(accountNumber, 5_000, "1234");

        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw(accountNumber, 1_000, "0000"));
    }

    @Test
    public void testThatYouCanCheckBalance() {
        bank.deposit(accountNumber, 5_000, "1234");

        assertEquals(5_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatYouCanChangePin() {
        bank.changePin(accountNumber, "1234", "5678");

        assertEquals(0, bank.checkBalance(accountNumber, "5678"));
        assertThrows(IllegalArgumentException.class,
                () -> bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatUnknownAccountIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.checkBalance("9087654321", "1234"));
    }

    @Test
    public void testThatPhoneNumberCannotBeUsedAsAccountNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.checkBalance(PHONE, "1234"));
    }
}
