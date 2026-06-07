import java.util.*;

// ====================== LOANABLE INTERFACE ======================
interface Loanable {
    void applyLoan(double amount, int years, double income);
    void repayLoan(double amount);
    void viewLoanDetails();
}

// ====================== LOAN CLASS ======================
class Loan {

    private double loanAmount;
    private double interestRate;
    private int years;

    private double totalAmount;
    private double remainingBalance;
    private double monthlyEMI;

    private ArrayList<String> paymentHistory =
            new ArrayList<>();

    public Loan(double loanAmount,
                int years,
                double interestRate) {

        this.loanAmount = loanAmount;
        this.years = years;
        this.interestRate = interestRate;

        // Simple Interest Formula
        double interest =
                (loanAmount * interestRate * years) / 100;

        totalAmount = loanAmount + interest;

        remainingBalance = totalAmount;

        monthlyEMI =
                totalAmount / (years * 12);
    }

    // ====================== REPAY LOAN ======================
    public void repay(double amount) {

        if (amount <= 0) {
            System.out.println(
                    "Invalid repayment amount!");
            return;
        }

        if (amount > remainingBalance) {
            System.out.println(
                    "Amount exceeds remaining balance!");
            return;
        }

        remainingBalance -= amount;

        paymentHistory.add(
                "Paid Rs. " + amount +
                        " | Remaining Balance: Rs. "
                        + remainingBalance);

        System.out.println(
                "Loan repayment successful!");
    }

    // ====================== SHOW LOAN DETAILS ======================
    public void showLoanDetails() {

        System.out.println("\n--- Loan Details ---");

        System.out.println(
                "Loan Amount: Rs. " + loanAmount);

        System.out.println(
                "Interest Rate: " + interestRate + "%");

        System.out.println(
                "Loan Period: " + years + " years");

        System.out.println(
                "Monthly EMI: Rs. " + monthlyEMI);

        System.out.println(
                "Remaining Balance: Rs. "
                        + remainingBalance);
    }

    // ====================== VIEW PAYMENT HISTORY ======================
    public void viewPaymentHistory() {

        System.out.println(
                "\n--- Loan Payment History ---");

        if (paymentHistory.isEmpty()) {

            System.out.println(
                    "No loan payments made yet.");

            return;
        }

        for (String payment : paymentHistory) {
            System.out.println(payment);
        }
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getMonthlyEMI() {
        return monthlyEMI;
    }
}

// ====================== USER CLASS ======================
class User implements Loanable {

    private String username;
    private String password;
    private String email;

    private double balance;

    private Loan loan;

    // Account Statement
    private ArrayList<String> accountStatement =
            new ArrayList<>();

    public User(String username,
                String password,
                String email,
                double balance) {

        this.username = username;
        this.password = password;
        this.email = email;
        this.balance = balance;
    }

    // ====================== GETTERS ======================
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

    // ====================== DEPOSIT ======================
    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

            accountStatement.add(
                    "Deposited Rs. " + amount);

            System.out.println(
                    "Deposit successful!");

        } else {

            System.out.println(
                    "Invalid deposit amount!");
        }
    }

    // ====================== WITHDRAW ======================
    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println(
                    "Invalid withdrawal amount!");

        } else if (amount > balance) {

            System.out.println(
                    "Insufficient balance!");

        } else {

            balance -= amount;

            accountStatement.add(
                    "Withdrawn Rs. " + amount);

            System.out.println(
                    "Withdrawal successful!");
        }
    }

    // ====================== APPLY LOAN ======================
    @Override
    public void applyLoan(double amount,
                          int years,
                          double income) {

        if (loan != null) {

            System.out.println(
                    "You already have an active loan!");

            return;
        }

        // Loan Approval Logic
        if (balance >= 5000 && income >= 20000) {

            loan = new Loan(
                    amount,
                    years,
                    10);

            accountStatement.add(
                    "Loan Approved Rs. " + amount);

            System.out.println(
                    "Loan Approved Successfully!");

            System.out.println(
                    "Monthly EMI: Rs. "
                            + loan.getMonthlyEMI());

        } else {

            System.out.println(
                    "Loan not approved!");
        }
    }

    // ====================== REPAY LOAN ======================
    @Override
    public void repayLoan(double amount) {

        if (loan == null) {

            System.out.println(
                    "No active loan found!");

            return;
        }

        loan.repay(amount);

        accountStatement.add(
                "Loan Repayment Rs. " + amount);

        if (loan.getRemainingBalance() == 0) {

            System.out.println(
                    "Loan fully repaid!");

            loan = null;
        }
    }

    // ====================== VIEW LOAN ======================
    @Override
    public void viewLoanDetails() {

        if (loan == null) {

            System.out.println(
                    "No active loan!");

        } else {

            loan.showLoanDetails();
        }
    }

    // ====================== ACCOUNT DETAILS ======================
    public void viewAccountDetails() {

        System.out.println(
                "\n--- Account Details ---");

        System.out.println(
                "Username: " + username);

        System.out.println(
                "Email: " + email);

        System.out.println(
                "Balance: Rs. " + balance);
    }

    // ====================== ACCOUNT STATEMENT ======================
    public void viewStatement() {

        System.out.println(
                "\n--- Account Statement ---");

        if (accountStatement.isEmpty()) {

            System.out.println(
                    "No transactions available.");

            return;
        }

        for (String record : accountStatement) {
            System.out.println(record);
        }
    }

    // ====================== PAYMENT HISTORY ======================
    public void viewLoanPaymentHistory() {

        if (loan == null) {

            System.out.println(
                    "No active loan!");

        } else {

            loan.viewPaymentHistory();
        }
    }

    public boolean hasLoan() {
        return loan != null;
    }
}

// ====================== MAIN CLASS ======================
public class BankSystemWeek11 {

    static ArrayList<User> users =
            new ArrayList<>();

    // ====================== MAIN METHOD ======================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println(
                    "\n===== BANK MANAGEMENT SYSTEM =====");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. System Statistics");
            System.out.println("4. Exit");

            System.out.print(
                    "Enter your choice: ");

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
                    showSystemStatistics();
                    break;

                case 4:
                    System.out.println(
                            "Exiting system...");
                    break;

                default:
                    System.out.println(
                            "Invalid choice!");
            }

        } while (choice != 4);
    }

    // ====================== REGISTER ======================
    static void register(Scanner sc) {

        System.out.print(
                "Enter Username: ");

        String username =
                sc.nextLine();

        System.out.print(
                "Enter Password: ");

        String password =
                sc.nextLine();

        System.out.print(
                "Enter Email: ");

        String email =
                sc.nextLine();

        System.out.print(
                "Enter Initial Balance: ");

        double balance =
                sc.nextDouble();

        User user =
                new User(
                        username,
                        password,
                        email,
                        balance);

        users.add(user);

        System.out.println(
                "Registration successful!");
    }

    // ====================== LOGIN ======================
    static void login(Scanner sc) {

        System.out.print(
                "Enter Username: ");

        String username =
                sc.nextLine();

        System.out.print(
                "Enter Password: ");

        String password =
                sc.nextLine();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    &&
                    user.getPassword().equals(password)) {

                System.out.println(
                        "Login successful!");

                userMenu(sc, user);

                return;
            }
        }

        System.out.println(
                "Invalid username or password!");
    }

    // ====================== USER MENU ======================
    static void userMenu(Scanner sc,
                         User user) {

        int choice;

        do {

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
                    "8. View Account Statement");

            System.out.println(
                    "9. View Loan Payment History");

            System.out.println(
                    "10. Logout");

            System.out.print(
                    "Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println(
                            "Balance: Rs. "
                                    + user.getBalance());

                    break;

                case 2:

                    System.out.print(
                            "Enter Deposit Amount: ");

                    double deposit =
                            sc.nextDouble();

                    user.deposit(deposit);

                    break;

                case 3:

                    System.out.print(
                            "Enter Withdrawal Amount: ");

                    double withdraw =
                            sc.nextDouble();

                    user.withdraw(withdraw);

                    break;

                case 4:

                    user.viewAccountDetails();

                    break;

                case 5:

                    System.out.print(
                            "Enter Loan Amount: ");

                    double loanAmount =
                            sc.nextDouble();

                    System.out.print(
                            "Enter Loan Period (Years): ");

                    int years =
                            sc.nextInt();

                    System.out.print(
                            "Enter Monthly Income: ");

                    double income =
                            sc.nextDouble();

                    user.applyLoan(
                            loanAmount,
                            years,
                            income);

                    break;

                case 6:

                    System.out.print(
                            "Enter Repayment Amount: ");

                    double repay =
                            sc.nextDouble();

                    user.repayLoan(repay);

                    break;

                case 7:

                    user.viewLoanDetails();

                    break;

                case 8:

                    user.viewStatement();

                    break;

                case 9:

                    user.viewLoanPaymentHistory();

                    break;

                case 10:

                    System.out.println(
                            "Logged out successfully!");

                    break;

                default:

                    System.out.println(
                            "Invalid choice!");
            }

        } while (choice != 10);
    }

    // ====================== SYSTEM STATISTICS ======================
    static void showSystemStatistics() {

        int totalUsers = users.size();

        int totalLoanUsers = 0;

        double totalBankBalance = 0;

        for (User user : users) {

            totalBankBalance +=
                    user.getBalance();

            if (user.hasLoan()) {
                totalLoanUsers++;
            }
        }

        System.out.println(
                "\n===== SYSTEM STATISTICS =====");

        System.out.println(
                "Total Users: "
                        + totalUsers);

        System.out.println(
                "Users With Active Loans: "
                        + totalLoanUsers);

        System.out.println(
                "Total Bank Balance: Rs. "
                        + totalBankBalance);
    }
}