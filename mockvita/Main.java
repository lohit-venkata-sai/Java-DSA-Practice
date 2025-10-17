import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int balance = sc.nextInt();
            int n = sc.nextInt();
            ManageAcc bank = new ManageAcc(balance);
            sc.nextLine(); // Consume the newline left after reading n

            for (int i = 0; i < n; i++) {
                String input = sc.nextLine();
                String[] parts = input.split(" ");
                String command = parts[0];

                switch (command) {
                    case "read":
                        bank.read();
                        break;
                    case "commit":
                        bank.commit();
                        break;
                    case "credit":
                        if (parts.length > 1) {
                            bank.credit(Integer.parseInt(parts[1]));
                        }
                        break;
                    case "debit":
                        if (parts.length > 1) {
                            bank.debit(Integer.parseInt(parts[1]));
                        }
                        break;
                    case "abort":
                        bank.abort();
                        break;
                    case "rollback":
                        if (parts.length > 1) {
                            bank.rollback(Integer.parseInt(parts[1]));
                        }
                        break;
                    default:
                        System.out.println("Invalid command.");
                        break;
                }
            }
        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("Invalid input format.");
        } finally {
            sc.close();
        }
    }
}

class ManageAcc {
    int committedBalance;
    int currentBalance;
    Map<Integer, Integer> commitLog = new HashMap<>();
    int commitCounter = 0;

    // Constructor to initialize the account with a starting balance
    ManageAcc(int val) {
        this.committedBalance = val;
        this.currentBalance = val;
    }

    // Displays the current (uncommitted) balance
    public void read() {
        System.out.println(this.currentBalance);
    }

    // Credits an amount to the current balance
    public void credit(int amt) {
        this.currentBalance += amt;
    }

    // Debits an amount from the current balance
    public void debit(int amt) {
        this.currentBalance -= amt;
    }

    // Commits the current balance, making it the new base state
    public void commit() {
        this.committedBalance = this.currentBalance;
        this.commitLog.put(++commitCounter, committedBalance);
    }

    // Reverts all uncommitted changes back to the last committed state
    public void abort() {
        this.currentBalance = this.committedBalance;
    }

    // Rollback to a specific committed state
    public void rollback(int commitNo) {
        if (commitLog.containsKey(commitNo)) {
            this.currentBalance = commitLog.get(commitNo);
            this.committedBalance = this.currentBalance; // Update the committed state
            System.out.println("Rollback to commit " + commitNo + " successful.");
        } else {
            System.out.println("Invalid commit number. Rollback failed.");
        }
    }
}