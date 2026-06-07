import java.io.*;
import java.util.*;

// Custom Exceptions
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class LoanNotApprovedException extends Exception {
    public LoanNotApprovedException(String message) {
        super(message);
    }
}

class InvalidLoanPaymentException extends Exception {
    public InvalidLoanPaymentException(String message) {
        super(message);
    }
}

// Loanable Interface
interface Loanable {
    void applyLoan(double amount, int years, double income)
            throws LoanNotApprovedException;

    void repayLoan(double amount)
            throws InvalidLoanPaymentException;

    void viewLoanDetails();
}

// Loan Class
class Loan {
    private double loanAmount;
    private double interestRate;
    private int years;
    private double remainingBalance;
    private double monthlyPayment;

    public Loan(double loanAmount, int years) {
        this.loanAmount = loanAmount;
        this.years = years;
        this.interestRate = 10.0;

        double totalInterest = (loanAmount * interestRate * years) / 100;
        this.remainingBalance = loanAmount + totalInterest;

        this.monthlyPayment = remainingBalance / (years * 12);
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void repay(double amount)
            throws InvalidLoanPaymentException {

        if (amount <= 0) {
            throw new InvalidLoanPaymentException(
                    "Payment amount must be greater than 0!");
        }

        if (amount > remainingBalance) {
            throw new InvalidLoanPaymentException(
                    "Payment exceeds remaining loan balance!");
        }

        remainingBalance -= amount;

        System.out.println("Loan payment successful!");
        System.out.println("Remaining Loan Balance: Rs. "
                + remainingBalance);
    }

    public void showLoanDetails() {
        System.out.println("\n--- Loan Details ---");
        System.out.println("Loan Amount: Rs. " + loanAmount);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Years: " + years);
        System.out.println("Monthly Payment: Rs. "
                + monthlyPayment);
        System.out.println("Remaining Balance: Rs. "
                + remainingBalance);
    }

    // Save Loan Data
    public String toCSV() {
        return loanAmount + "," + interestRate + ","
                + years + "," + remainingBalance
                + "," + monthlyPayment;
    }

    // Load Loan Data
    public static Loan fromCSV(String data) {
        String[] values = data.split(",");

        double loanAmount = Double.parseDouble(values[0]);
        int years = Integer.parseInt(values[2]);

        Loan loan = new Loan(loanAmount, years);

        loan.remainingBalance =
                Double.parseDouble(values[3]);

        loan.monthlyPayment =
                Double.parseDouble(values[4]);

        return loan;
    }
}

// User Class
class User implements Loanable {

    private String username;
    private String password;
    private String email;
    private double balance;
    private Loan loan;

    public User(String username,
                String password,
                String email,
                double balance) {

        this.username = username;
        this.password = password;
        this.email = email;
        this.balance = balance;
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

    public Loan getLoan() {
        return loan;
    }

    public void deposit(double amount) {
        balance += amount;

        System.out.println(
                "Deposit successful! New Balance: Rs. "
                        + balance);
    }

    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new InsufficientFundsException(
                    "Amount must be greater than 0!");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient balance!");
        }

        balance -= amount;

        System.out.println(
                "Withdrawal successful! New Balance: Rs. "
                        + balance);
    }

    // Loan Methods
    @Override
    public void applyLoan(double amount,
                          int years,
                          double income)
            throws LoanNotApprovedException {

        if (loan != null) {
            throw new LoanNotApprovedException(
                    "You already have an active loan!");
        }

        if (balance < 5000) {
            throw new LoanNotApprovedException(
                    "Minimum balance Rs.5000 required!");
        }

        if (income < 20000) {
            throw new LoanNotApprovedException(
                    "Income too low for loan approval!");
        }

        loan = new Loan(amount, years);

        System.out.println("Loan Approved Successfully!");
        System.out.println("Monthly EMI: Rs. "
                + loan.getMonthlyPayment());
    }

    @Override
    public void repayLoan(double amount)
            throws InvalidLoanPaymentException {

        if (loan == null) {
            throw new InvalidLoanPaymentException(
                    "No active loan found!");
        }

        loan.repay(amount);

        if (loan.getRemainingBalance() == 0) {
            System.out.println(
                    "Loan fully repaid successfully!");
            loan = null;
        }
    }

    @Override
    public void viewLoanDetails() {

        if (loan == null) {
            System.out.println("No active loan!");
        } else {
            loan.showLoanDetails();
        }
    }

    // Save User Data
    public String toCSV() {

        String loanData = "null";

        if (loan != null) {
            loanData = loan.toCSV();
        }

        return username + "," + password + ","
                + email + "," + balance + ","
                + loanData;
    }

    // Load User Data
    public static User fromCSV(String line) {

        String[] values = line.split(",", 5);

        String username = values[0];
        String password = values[1];
        String email = values[2];
        double balance = Double.parseDouble(values[3]);

        User user = new User(
                username,
                password,
                email,
                balance);

        if (!values[4].equals("null")) {
            user.loan = Loan.fromCSV(values[4]);
        }

        return user;
    }
}

// Main Class
public class BankSystemWeek10 {

    static ArrayList<User> users = new ArrayList<>();

    static final String FILE_NAME = "users.csv";
    static final String COUNT_FILE = "count.txt";

    static int executionCount = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadExecutionCount();
        executionCount++;
        saveExecutionCount();

        loadUsers();

        System.out.println(
                "Program Execution Count: "
                        + executionCount);

        int choice;

        do {

            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Save Data");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            try {

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        register(sc);
                        break;

                    case 2:
                        login(sc);
                        break;

                    case 3:
                        saveUsers();
                        break;

                    case 4:
                        saveUsers();
                        System.out.println(
                                "Thank you for using system!");
                        break;

                    default:
                        System.out.println(
                                "Invalid choice!");
                }

            } catch (InputMismatchException e) {

                System.out.println(
                        "Invalid input! Enter number only.");

                sc.nextLine();

                choice = 0;
            }

        } while (choice != 4);
    }

    // Register User
    static void register(Scanner sc) {

        try {

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = Double.parseDouble(
                    sc.nextLine());

            User user = new User(
                    username,
                    password,
                    email,
                    balance);

            users.add(user);

            System.out.println(
                    "Registration successful!");

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid balance input!");
        }
    }

    // Login
    static void login(Scanner sc) {

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                System.out.println(
                        "Login successful!");

                userMenu(sc, user);
                return;
            }
        }

        System.out.println(
                "Invalid username or password!");
    }

    // User Menu
    static void userMenu(Scanner sc, User user) {

        int choice;

        do {

            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Apply Loan");
            System.out.println("5. Repay Loan");
            System.out.println("6. View Loan Details");
            System.out.println("7. Logout");

            System.out.print("Enter choice: ");

            try {

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.println(
                                "Current Balance: Rs. "
                                        + user.getBalance());
                        break;

                    case 2:

                        System.out.print(
                                "Enter amount: ");

                        double deposit =
                                sc.nextDouble();

                        user.deposit(deposit);

                        break;

                    case 3:

                        System.out.print(
                                "Enter amount: ");

                        double withdraw =
                                sc.nextDouble();

                        user.withdraw(withdraw);

                        break;

                    case 4:

                        System.out.print(
                                "Enter loan amount: ");

                        double loanAmount =
                                sc.nextDouble();

                        System.out.print(
                                "Enter years: ");

                        int years =
                                sc.nextInt();

                        System.out.print(
                                "Enter monthly income: ");

                        double income =
                                sc.nextDouble();

                        user.applyLoan(
                                loanAmount,
                                years,
                                income);

                        break;

                    case 5:

                        System.out.print(
                                "Enter repayment amount: ");

                        double repay =
                                sc.nextDouble();

                        user.repayLoan(repay);

                        break;

                    case 6:
                        user.viewLoanDetails();
                        break;

                    case 7:
                        System.out.println(
                                "Logged out successfully!");
                        break;

                    default:
                        System.out.println(
                                "Invalid choice!");
                }

            } catch (InputMismatchException e) {

                System.out.println(
                        "Invalid input! Numbers only.");

                sc.nextLine();

                choice = 0;

            } catch (InsufficientFundsException |
                     LoanNotApprovedException |
                     InvalidLoanPaymentException e) {

                System.out.println(
                        "Error: " + e.getMessage());

                choice = 0;
            }

        } while (choice != 7);
    }

    // Save Users to CSV File
    static void saveUsers() {

        try {

            PrintWriter pw =
                    new PrintWriter(
                            new FileWriter(FILE_NAME));

            for (User user : users) {
                pw.println(user.toCSV());
            }

            pw.close();

            System.out.println(
                    "Data saved successfully!");

        } catch (IOException e) {

            System.out.println(
                    "Error saving data!");
        }
    }

    // Load Users from CSV File
    static void loadUsers() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            Scanner fileScanner =
                    new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line =
                        fileScanner.nextLine();

                users.add(
                        User.fromCSV(line));
            }

            fileScanner.close();

            System.out.println(
                    "Data loaded successfully!");

        } catch (Exception e) {

            System.out.println(
                    "Error loading data!");
        }
    }

    // Save Program Execution Count
    static void saveExecutionCount() {

        try {

            PrintWriter pw =
                    new PrintWriter(
                            new FileWriter(COUNT_FILE));

            pw.println(executionCount);

            pw.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving execution count!");
        }
    }

    // Load Program Execution Count
    static void loadExecutionCount() {

        File file = new File(COUNT_FILE);

        if (!file.exists()) {
            executionCount = 0;
            return;
        }

        try {

            Scanner sc =
                    new Scanner(file);

            executionCount =
                    Integer.parseInt(
                            sc.nextLine());

            sc.close();

        } catch (Exception e) {

            executionCount = 0;
        }
    }
}