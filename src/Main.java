import java.util.Scanner;

public class Main {

    private final Bank bank;
    private final Scanner input = new Scanner(System.in);

    public Main(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = input.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> createAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> checkBalance();
                    case "5" -> changePin();
                    case "6" -> {
                        System.out.println("Thank you for banking with us. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: amount must be a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("""

                ===== ATM =====
                1. Create account
                2. Deposit
                3. Withdraw
                4. Check balance
                5. Change PIN
                6. Exit""");
        System.out.print("Choose an option: ");
    }

    private void createAccount() {
        String phoneNumber = prompt("Phone number (11 digits): ");
        String pin = prompt("Choose a 4-digit PIN: ");

        String accountNumber = bank.createAccount(phoneNumber, pin);
        System.out.println("Account created. Your account number is " + accountNumber);
    }

    private void deposit() {
        String accountNumber = prompt("Account number: ");
        int amount = Integer.parseInt(prompt("Amount to deposit: "));
        String pin = prompt("PIN: ");

        int balance = bank.deposit(accountNumber, amount, pin);
        System.out.println("Deposit successful. New balance: " + balance);
    }

    private void withdraw() {
        String accountNumber = prompt("Account number: ");
        int amount = Integer.parseInt(prompt("Amount to withdraw: "));
        String pin = prompt("PIN: ");

        int balance = bank.withdraw(accountNumber, amount, pin);
        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    private void checkBalance() {
        String accountNumber = prompt("Account number: ");
        String pin = prompt("PIN: ");

        System.out.println("Your balance is: " + bank.checkBalance(accountNumber, pin));
    }

    private void changePin() {
        String accountNumber = prompt("Account number: ");
        String oldPin = prompt("Old PIN: ");
        String newPin = prompt("New PIN: ");

        bank.changePin(accountNumber, oldPin, newPin);
        System.out.println("PIN changed successfully.");
    }

    private String prompt(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    public static void main(String[] args) {
        new Main(new Bank()).start();
    }
}