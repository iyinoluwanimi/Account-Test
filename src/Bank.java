import java.util.ArrayList;

public class Bank {

    private final ArrayList<Account> accounts = new ArrayList<>();

    public String createAccount(String phoneNumber, String pin) {
        validatePhoneNumber(phoneNumber);

        Account account = new Account(phoneNumber);

        if (findAccountOrNull(account.getAccountNumber()) != null) {
            throw new IllegalArgumentException("An account with this phone number already exists");
        }

        account.setPin(pin);
        accounts.add(account);

        return account.getAccountNumber();
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public int deposit(String accountNumber, int amount, String pin) {
        return findAccount(accountNumber).deposit(amount, pin);
    }

    public void changePin(String accountNumber, String oldPin, String newPin) {
        findAccount(accountNumber).changePin(oldPin, newPin);
    }

    private Account findAccount(String accountNumber) {
        Account account = findAccountOrNull(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        return account;
    }

    public int withdraw(String accountNumber, int amount, String pin) {
        Account account = findAccount(accountNumber);

        if (amount > 0 && account.checkBalance(pin) < amount) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        return account.withdraw(amount, pin);
    }

    public int checkBalance(String accountNumber, String pin) {
        return findAccount(accountNumber).checkBalance(pin);
    }

    private Account findAccountOrNull(String accountNumber) {
        for (int index = 0; index < accounts.size(); index++) {
            Account account = accounts.get(index);
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 11) {
            throw new IllegalArgumentException("Phone number must be exactly 11 digits");
        }

        for (int count = 0; count < phoneNumber.length(); count++) {
            if (phoneNumber.charAt(count) < '0' || phoneNumber.charAt(count) > '9') {
                throw new IllegalArgumentException("Phone number must contain only numbers");
            }
        }

        if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must start with 0");
        }
    }
}
