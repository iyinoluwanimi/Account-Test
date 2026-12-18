public class Account {

    private int balance;
    private String pin;
    private String phoneNumber;
    private String accountNumber;

    public Account() {
    }

    public Account(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.accountNumber = phoneNumber.substring(1);
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setPin(String pin) {
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        for (int count = 0; count < pin.length(); count++) {
            if (pin.charAt(count) < '0' || pin.charAt(count) > '9') {
                throw new IllegalArgumentException("PIN must contain only numbers");
            }
        }

        this.pin = pin;
    }

    public boolean validatePin(String pin) {
        return this.pin != null && this.pin.equals(pin);
    }

    public int deposit(int amount, String pin) {
        if (!validatePin(pin)) {
            throw new IllegalArgumentException("Incorrect PIN");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        return balance += amount;
    }

    public int withdraw(int amount, String pin) {
        if (!validatePin(pin)) {
            throw new IllegalArgumentException("Incorrect PIN");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (balance >= amount) {
            return balance -= amount;
        }

        return balance;
    }

    public int checkBalance(String pin) {
        if (!validatePin(pin)) {
            throw new IllegalArgumentException("Incorrect PIN");
        }

        return balance;
    }

    public void changePin(String oldPin, String newPin) {
        if (!validatePin(oldPin)) {
            throw new IllegalArgumentException("Incorrect old PIN");
        }

        if (newPin == null || newPin.length() != 4) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        for (int count = 0; count < newPin.length(); count++) {
            if (newPin.charAt(count) < '0' || newPin.charAt(count) > '9') {
                throw new IllegalArgumentException("PIN must contain only numbers");
            }
        }

        this.pin = newPin;
    }
}