import java.util.Scanner;

// Loanable interface
interface Loanable {
    void applyLoan(double amount, int years);
    void repayLoan(double amount);
    void viewLoanDetails();
}

// Loan class
class Loan {
    private double loanAmount;
    private double interestRate;
    private int years;
    private double balance;

    public Loan(double loanAmount, int years) {
        this.loanAmount = loanAmount;
        this.years = years;
        this.interestRate = 0.10; // 10% interest
        this.balance = loanAmount + (loanAmount * interestRate * years);
    }

    public double getBalance() {
        return balance;
    }

    public void repay(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;

            if (balance < 0) {
                balance = 0;
            }

            System.out.println("Repayment successful!");
            System.out.println("Remaining Loan Balance: Rs. " + balance);
        } else {
            System.out.println("Invalid repayment amount!");
        }
    }

    public void viewDetails() {
        System.out.println("\n--- Loan Details ---");
        System.out.println("Loan Amount: Rs. " + loanAmount);
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
        System.out.println("Loan Period: " + years + " years");
        System.out.println("Remaining Balance: Rs. " + balance);
    }
}

// User class
class User implements Loanable {
    private String username;
    private String password;
    private String email;
    private double balance;
    private Loan loan;

    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.balance = 0.0;
        this.loan = null;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }

    // Apply Loan
    @Override
    public void applyLoan(double amount, int years) {

        if (amount <= 0 || years <= 0) {
            System.out.println("Invalid loan details!");
            return;
        }

        if (loan == null) {
            loan = new Loan(amount, years);

            System.out.println("Loan approved successfully!");
            System.out.println("Total Loan Balance: Rs. " + loan.getBalance());
        } else {
            System.out.println("You already have an active loan!");
        }
    }

    // Repay Loan
    @Override
    public void repayLoan(double amount) {

        if (loan != null) {
            loan.repay(amount);

            if (loan.getBalance() <= 0) {
                System.out.println("Congratulations! Loan fully repaid.");
                loan = null;
            }

        } else {
            System.out.println("No active loan found!");
        }
    }

    // View Loan Details
    @Override
    public void viewLoanDetails() {

        if (loan != null) {
            loan.viewDetails();
        } else {
            System.out.println("No active loan found!");
        }
    }
}

public class BankSystemWeek7 {

    static User[] users = new User[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    register(sc);
                    break;

                case 2:
                    loginUser(sc);
                    break;

                case 3:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }

    // Password Validation
    static boolean isValidPassword(String pass) {

        if (pass.length() < 6) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;

        for (char ch : pass.toCharArray()) {

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
        }

        return hasDigit && hasUpper;
    }

    // Email Validation
    static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    // Register User
    static void register(Scanner sc) {

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        // Duplicate username check
        for (int i = 0; i < count; i++) {

            if (users[i].getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        // Password input
        String password;

        while (true) {

            System.out.print("Enter password (min 6 chars, 1 digit, 1 uppercase): ");
            password = sc.nextLine().trim();

            if (isValidPassword(password)) {
                break;
            } else {
                System.out.println("Weak password! Try again.");
            }
        }

        // Email input
        String email;

        while (true) {

            System.out.print("Enter email: ");
            email = sc.nextLine().trim();

            if (isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid email!");
            }
        }

        // Initial Deposit
        System.out.print("Enter initial deposit: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        if (balance < 0) {
            System.out.println("Invalid balance amount!");
            return;
        }

        users[count] = new User(username, password, email);

        users[count].deposit(balance);

        count++;

        System.out.println("User registered successfully!");
    }

    // Login User
    static void loginUser(Scanner sc) {

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine().trim();

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (users[i].getUsername().equals(username)
                    && users[i].getPassword().equals(password)
                    && users[i].getEmail().equals(email)) {

                System.out.println("Login successful!");
                System.out.println("Welcome " + username);

                userMenu(sc, users[i]);

                return;
            }
        }

        System.out.println("Invalid username, password, or email!");
    }

    // User Menu
    static void userMenu(Scanner sc, User user) {

        int choice;

        do {

            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account Details");
            System.out.println("5. Apply Loan");
            System.out.println("6. Repay Loan");
            System.out.println("7. View Loan Details");
            System.out.println("8. Logout");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: Rs. " + user.getBalance());
                    break;

                case 2:
                    deposit(sc, user);
                    break;

                case 3:
                    withdraw(sc, user);
                    break;

                case 4:
                    viewAccountDetails(user);
                    break;

                case 5:
                    applyLoan(sc, user);
                    break;

                case 6:
                    repayLoan(sc, user);
                    break;

                case 7:
                    user.viewLoanDetails();
                    break;

                case 8:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);
    }

    // Deposit
    static void deposit(Scanner sc, User user) {

        System.out.print("Enter deposit amount: ");

        double amount = sc.nextDouble();

        user.deposit(amount);

        System.out.println("Current Balance: Rs. " + user.getBalance());
    }

    // Withdraw
    static void withdraw(Scanner sc, User user) {

        System.out.print("Enter withdrawal amount: ");

        double amount = sc.nextDouble();

        if (user.withdraw(amount)) {

            System.out.println("Withdrawal successful!");
            System.out.println("Current Balance: Rs. " + user.getBalance());

        } else {

            System.out.println("Invalid transaction!");
        }
    }

    // View Account Details
    static void viewAccountDetails(User user) {

        System.out.println("\n--- Account Details ---");

        System.out.println("Username: " + user.getUsername());

        System.out.println("Email: " + user.getEmail());

        System.out.println("Balance: Rs. " + user.getBalance());
    }

    // Apply Loan
    static void applyLoan(Scanner sc, User user) {

        System.out.print("Enter loan amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter loan period (years): ");
        int years = sc.nextInt();

        user.applyLoan(amount, years);
    }

    // Repay Loan
    static void repayLoan(Scanner sc, User user) {

        System.out.print("Enter repayment amount: ");
        double amount = sc.nextDouble();

        user.repayLoan(amount);
    }
}