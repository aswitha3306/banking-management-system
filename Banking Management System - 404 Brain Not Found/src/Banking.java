import java.util.*;
public class Banking {
    static class Account {
        private int accountNo;
        private String holderName;
        private double balance;
        Account(int accountNo, String holderName, double balance) {
            this.accountNo = accountNo;
            this.holderName = holderName;
            this.balance = balance;
        }
        int getAccountNo() {
            return accountNo;
        }
        void deposit(double amount) {
            balance += amount;
        }
        boolean withdraw(double amount) {
            if (amount > balance)
                return false;
            balance -= amount;
            return true;
        }
        void display() {
            System.out.println("\nAccount Number : " + accountNo);
            System.out.println("Holder Name    : " + holderName);
            System.out.println("Balance        : ₹" + balance);
        }
        void calculateInterest(int years) {
            double rate = 5.0;
            double interest = (balance * rate * years) / 100;
            System.out.println("\n------ Interest Calculator ------");
            System.out.println("Current Balance : ₹" + balance);
            System.out.println("Interest Rate   : " + rate + "%");
            System.out.println("Years           : " + years);
            System.out.println("Interest Amount : ₹" + interest);
            System.out.println("Total Amount    : ₹" + (balance + interest));
        }
    }
    static class Bank {
        private ArrayList<Account> accounts = new ArrayList<>();
        private Account findAccount(int accNo) {
            for (Account acc : accounts) {
                if (acc.getAccountNo() == accNo)
                    return acc;
            }
            return null;
        }
        void createAccount(int accNo, String name, double balance) {
            if (findAccount(accNo) != null) {
                System.out.println("Account Number already exists.");
                return;
            }
            if (balance < 0) {
                System.out.println("Initial Balance cannot be negative.");
                return;
            }
            accounts.add(new Account(accNo, name, balance));
            System.out.println("Account Created Successfully.");
        }
        void deposit(int accNo, double amount) {
            Account acc = findAccount(accNo);
            if (acc == null) {
                System.out.println("Account Not Found.");
                return;
            }
            if (amount <= 0) {
                System.out.println("Invalid Amount.");
                return;
            }
            acc.deposit(amount);
            System.out.println("Deposit Successful.");
        }
        void withdraw(int accNo, double amount) {
            Account acc = findAccount(accNo);
            if (acc == null) {
                System.out.println("Account Not Found.");
                return;
            }
            if (amount <= 0) {
                System.out.println("Invalid Amount.");
                return;
            }
            if (acc.withdraw(amount))
                System.out.println("Withdrawal Successful.");
            else
                System.out.println("Insufficient Balance.");
        }
        void transfer(int fromAcc, int toAcc, double amount) {
            Account sender = findAccount(fromAcc);
            Account receiver = findAccount(toAcc);
            if (sender == null || receiver == null) {
                System.out.println("Invalid Account Number.");
                return;
            }
            if (amount <= 0) {
                System.out.println("Invalid Amount.");
                return;
            }
            if (!sender.withdraw(amount)) {
                System.out.println("Insufficient Balance.");
                return;
            }
            receiver.deposit(amount);
            System.out.println("Transfer Successful.");
        }
        void searchAccount(int accNo) {
            Account acc = findAccount(accNo);
            if (acc == null)
                System.out.println("Account Not Found.");
            else
                acc.display();
        }
        void totalAccounts() {
            System.out.println("Total Accounts : " + accounts.size());
        }
        void interestCalculator(int accNo, int years) {
            Account acc = findAccount(accNo);
            if (acc == null) {
                System.out.println("Account Not Found.");
                return;
            }
            acc.calculateInterest(years);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Search Account");
            System.out.println("6. Total Accounts");
            System.out.println("7. Interest Calculator");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(accNo, name, balance);
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    bank.deposit(sc.nextInt(), sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    bank.withdraw(sc.nextInt(), sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter Sender Account Number: ");
                    int from = sc.nextInt();
                    System.out.print("Enter Receiver Account Number: ");
                    int to = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    bank.transfer(from, to, amount);
                    break;
                case 5:
                    System.out.print("Enter Account Number: ");
                    bank.searchAccount(sc.nextInt());
                    break;
                case 6:
                    bank.totalAccounts();
                    break;
                case 7:
                    System.out.print("Enter Account Number: ");
                    int account = sc.nextInt();
                    System.out.print("Enter Number of Years: ");
                    int years = sc.nextInt();
                    bank.interestCalculator(account, years);
                    break;
                case 8:
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}