import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception Classes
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

    void applyLoan(double amount, double income, int years)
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
    private double monthlyPayment;
    private double remainingBalance;

    ArrayList<String> paymentHistory = new ArrayList<>();

    public Loan(double loanAmount, int years) {

        this.loanAmount = loanAmount;
        this.years = years;
        this.interestRate = 10.0;

        double monthlyRate = (interestRate / 100) / 12;

        int months = years * 12;

        // EMI Formula
        monthlyPayment =
                (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, months))
                        / (Math.pow(1 + monthlyRate, months) - 1);

        remainingBalance = monthlyPayment * months;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    // Repay Loan
    public void repay(double amount)
            throws InvalidLoanPaymentException {

        if (amount <= 0) {

            throw new InvalidLoanPaymentException(
                    "Repayment amount must be greater than 0!");
        }

        if (amount > remainingBalance) {

            throw new InvalidLoanPaymentException(
                    "Repayment amount exceeds remaining loan balance!");
        }

        remainingBalance -= amount;

        paymentHistory.add("Paid Rs. " + amount);

        System.out.println("Payment successful!");
        System.out.println("Remaining Loan Balance: Rs. " +
                remainingBalance);
    }

    // View Loan Details
    public void viewDetails() {

        System.out.println("\n===== LOAN DETAILS =====");

        System.out.println("Loan Amount: Rs. " + loanAmount);

        System.out.println("Interest Rate: " + interestRate + "%");

        System.out.println("Loan Period: " + years + " years");

        System.out.printf("Monthly EMI: Rs. %.2f\n",
                monthlyPayment);

        System.out.printf("Remaining Balance: Rs. %.2f\n",
                remainingBalance);

        System.out.println("\n--- Payment History ---");

        if (paymentHistory.size() == 0) {

            System.out.println("No payments made yet.");

        } else {

            for (String history : paymentHistory) {

                System.out.println(history);
            }
        }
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
                String email) {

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

    // Deposit
    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

            System.out.println("Deposit successful!");

        } else {

            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {

            throw new InsufficientFundsException(
                    "Withdrawal amount must be greater than 0!");
        }

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient balance!");
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
    }

    // Apply Loan
    @Override
    public void applyLoan(double amount,
                          double income,
                          int years)
            throws LoanNotApprovedException {

        if (loan != null) {

            throw new LoanNotApprovedException(
                    "You already have an active loan!");
        }

        if (balance >= 5000 && income >= 20000) {

            loan = new Loan(amount, years);

            System.out.println("Loan Approved!");

            System.out.printf("Monthly EMI: Rs. %.2f\n",
                    loan.getMonthlyPayment());

        } else {

            throw new LoanNotApprovedException(
                    "Loan Rejected! Minimum balance Rs.5000 and income Rs.20000 required.");
        }
    }

    // Repay Loan
    @Override
    public void repayLoan(double amount)
            throws InvalidLoanPaymentException {

        if (loan == null) {

            throw new InvalidLoanPaymentException(
                    "No active loan found!");
        }

        loan.repay(amount);

        if (loan.getRemainingBalance() <= 0) {

            System.out.println("Loan fully repaid!");

            loan = null;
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

// Main Class
public class BankSystemWeek9 {

    static User[] users = new User[100];

    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {

            try {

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

            } catch (InputMismatchException e) {

                System.out.println(
                        "Invalid input! Please enter numeric value.");

                sc.nextLine();
            }

        } while (choice != 3);

        sc.close();
    }

    // Password Validation
    static boolean isValidPassword(String pass) {

        if (pass.length() < 6)
            return false;

        boolean hasDigit = false;

        boolean hasUpper = false;

        for (char ch : pass.toCharArray()) {

            if (Character.isDigit(ch))
                hasDigit = true;

            if (Character.isUpperCase(ch))
                hasUpper = true;
        }

        return hasDigit && hasUpper;
    }

    // Email Validation
    static boolean isValidEmail(String email) {

        return email.contains("@")
                && email.contains(".");
    }

    // Register
    static void register(Scanner sc) {

        try {

            System.out.print("Enter username: ");

            String username = sc.nextLine().trim();

            // Duplicate Username Check
            for (int i = 0; i < count; i++) {

                if (users[i].getUsername()
                        .equals(username)) {

                    System.out.println(
                            "Username already exists!");

                    return;
                }
            }

            // Password
            String password;

            while (true) {

                System.out.print(
                        "Enter password (min 6 chars, 1 digit, 1 uppercase): ");

                password = sc.nextLine().trim();

                if (isValidPassword(password)) {

                    break;

                } else {

                    System.out.println(
                            "Weak password!");
                }
            }

            // Email
            String email;

            while (true) {

                System.out.print("Enter email: ");

                email = sc.nextLine().trim();

                if (isValidEmail(email)) {

                    break;

                } else {

                    System.out.println(
                            "Invalid email!");
                }
            }

            // NumberFormatException Example
            System.out.print("Enter initial deposit: ");

            String balanceInput = sc.nextLine();

            double balance =
                    Double.parseDouble(balanceInput);

            users[count] =
                    new User(username,
                            password,
                            email);

            users[count].deposit(balance);

            count++;

            System.out.println(
                    "User registered successfully!");

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid numeric value entered!");
        }
    }

    // Login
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

                userMenu(sc, users[i]);

                return;
            }
        }

        System.out.println(
                "Invalid username/password/email!");
    }

    // User Menu
    static void userMenu(Scanner sc,
                         User user) {

        int choice = 0;

        do {

            try {

                System.out.println(
                        "\n===== USER MENU =====");

                System.out.println(
                        "1. Check Balance");

                System.out.println(
                        "2. Deposit");

                System.out.println(
                        "3. Withdraw");

                System.out.println(
                        "4. View Account Details");

                System.out.println(
                        "5. Apply Loan");

                System.out.println(
                        "6. Repay Loan");

                System.out.println(
                        "7. View Loan Details");

                System.out.println(
                        "8. Logout");

                System.out.print(
                        "Enter your choice: ");

                choice = sc.nextInt();

                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.println(
                                "Balance: Rs. "
                                        + user.getBalance());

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

                        System.out.println(
                                "Logged out successfully!");

                        break;

                    default:

                        System.out.println(
                                "Invalid choice!");
                }

            } catch (InputMismatchException e) {

                System.out.println(
                        "Invalid input! Enter numbers only.");

                sc.nextLine();
            }

        } while (choice != 8);
    }

    // Deposit
    static void deposit(Scanner sc,
                        User user) {

        try {

            System.out.print(
                    "Enter deposit amount: ");

            String amountInput =
                    sc.nextLine();

            double amount =
                    Double.parseDouble(amountInput);

            user.deposit(amount);

            System.out.println(
                    "Updated Balance: Rs. "
                            + user.getBalance());

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid amount entered!");
        }
    }

    // Withdraw
    static void withdraw(Scanner sc,
                         User user) {

        try {

            System.out.print(
                    "Enter withdrawal amount: ");

            String amountInput =
                    sc.nextLine();

            double amount =
                    Double.parseDouble(amountInput);

            user.withdraw(amount);

            System.out.println(
                    "Updated Balance: Rs. "
                            + user.getBalance());

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid amount entered!");

        } catch (InsufficientFundsException e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // View Account Details
    static void viewAccountDetails(User user) {

        System.out.println(
                "\n===== ACCOUNT DETAILS =====");

        System.out.println(
                "Username: "
                        + user.getUsername());

        System.out.println(
                "Email: "
                        + user.getEmail());

        System.out.println(
                "Balance: Rs. "
                        + user.getBalance());
    }

    // Apply Loan
    static void applyLoan(Scanner sc,
                          User user) {

        try {

            System.out.print(
                    "Enter loan amount: ");

            double amount =
                    Double.parseDouble(
                            sc.nextLine());

            System.out.print(
                    "Enter monthly income: ");

            double income =
                    Double.parseDouble(
                            sc.nextLine());

            System.out.print(
                    "Enter loan period (years): ");

            int years =
                    Integer.parseInt(
                            sc.nextLine());

            user.applyLoan(amount,
                    income,
                    years);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid numeric value!");

        } catch (LoanNotApprovedException e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // Repay Loan
    static void repayLoan(Scanner sc,
                          User user) {

        try {

            System.out.print(
                    "Enter repayment amount: ");

            double amount =
                    Double.parseDouble(
                            sc.nextLine());

            user.repayLoan(amount);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid numeric value!");

        } catch (InvalidLoanPaymentException e) {

            System.out.println(
                    e.getMessage());
        }
    }
}