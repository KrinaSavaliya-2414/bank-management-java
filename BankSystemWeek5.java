import java.util.Scanner;

// BankAccount class
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("New Balance: RS. " + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw Method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

// User class
class User {
    private String username;
    private String password;
    private String email;

    // HAS-A relationship
    private BankAccount account;

    // Constructor
    public User(String username, String password, String email, double balance) {
        this.username = username;
        this.password = password;
        this.email = email;

        // Link User with BankAccount
        account = new BankAccount(balance);
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public BankAccount getAccount() {
        return account;
    }
}

// Main Class
public class BankSystemWeek5 {

    static User[] users = new User[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- BANK MENU ---");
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
                    System.out.println("Program exited...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    // Password Input Method
    static String password(String msg, Scanner sc) {
        System.out.print(msg);
        return sc.next();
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

    // Register Method
    static void register(Scanner sc) {

        if (count >= 100) {
            System.out.println("User limit reached!");
            return;
        }

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        // Duplicate username check
        for (int i = 0; i < count; i++) {
            if (users[i].getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        // Password validation
        String password;

        while (true) {

            password = password(
                    "Enter password (Min 6 chars, 1 uppercase, 1 digit): ",
                    sc).trim();

            if (isValidPassword(password)) {
                break;
            } else {
                System.out.println("Weak password! Try again.");
            }
        }

        // Email validation
        String email;

        while (true) {

            System.out.print("Enter email: ");
            email = sc.next().trim();

            if (isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid email!");
            }
        }

        // Balance input
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Balance cannot be negative!");
            return;
        }

        // Create User object
        users[count] = new User(username, password, email, balance);

        count++;

        System.out.println("Login successful! Welcome " + username);
    }

    // Login Method
    static void loginUser(Scanner sc) {

        

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        String pass = password("Enter password: ", sc).trim();

        System.out.print("Enter email: ");
        String email = sc.next().trim();

        for (int i = 0; i < count; i++) {

            if (users[i].getUsername().equals(username)
                    && users[i].getPassword().equals(pass)
                    && users[i].getEmail().equals(email)) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome " + username);

                userMenu(sc, users[i]);

                return;
            }
        }

        System.out.println("Invalid username, password or email!");
    }

    // User Menu
    static void userMenu(Scanner sc, User user) {

        int choice;

        do {

            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account Details");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(
                            "Current Balance: RS. "
                                    + user.getAccount().getBalance());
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
                    System.out.println("Logged out successfully...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // Deposit Method
    static void deposit(Scanner sc, User user) {

        System.out.print("Enter deposit amount: ");

        double amount = sc.nextDouble();

        user.getAccount().deposit(amount);
    }

    // Withdraw Method
    static void withdraw(Scanner sc, User user) {

        System.out.print("Enter withdrawal amount: ");

        double amount = sc.nextDouble();

        if (user.getAccount().withdraw(amount)) {

            System.out.println("Withdrawal successful!");
            System.out.println(
                    "New Balance: RS. "
                            + user.getAccount().getBalance());

        } else {

            System.out.println("Invalid transaction!");
            System.out.println("Check your balance.");
        }
    }

    // View Account Details
    static void viewAccountDetails(User user) {

        System.out.println("\n--- ACCOUNT DETAILS ---");

        System.out.println("Username: " + user.getUsername());

        System.out.println("Email: " + user.getEmail());

        System.out.println(
                "Balance: RS. "
                        + user.getAccount().getBalance());
    }
}