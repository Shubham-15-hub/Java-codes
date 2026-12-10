import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private double balance;
    private static int userCount;

    static {
        userCount = 0;
    }

    Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        balance += amount;
        userCount++;
        System.out.println("Amount deposited successfully");
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        balance -= amount;
        userCount++;
        System.out.println("Amount withdrawn successfully");
    }

    public void checkBalance() {
        userCount++;
        System.out.println("Current Balance: " + balance);
    }

    public static void displayUsers() {
        System.out.println("Total Transactions: " + userCount);
    }
}

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account(5000);
        int choice;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        acc.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        acc.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        acc.checkBalance();
                        break;

                    case 4:
                        Account.displayUsers();
                        System.out.println("Thank you");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input");
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }
}
