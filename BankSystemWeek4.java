import java.util.Scanner;

// User class (replaces 2D array)
class User {
    private String username;
    private String password;
    private String email;
    private double balance;

    // Constructor
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.balance = 0.0; // default balance
    }

    // Getters and Setters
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

    public void deposite(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

public class BankSystemWeek4 {

    static User[] users = new User[100]; // Array of User objects
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    register(sc);
                    break;
                case 2:
                    loginUser(sc);
                    break;
                case 3:
                    System.out.println("Exit program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // password

    static String password(String p, Scanner sc) {
        System.out.print(p);
        return sc.next(); // read full password
    }

    // Validate Password

    static boolean isValidPassword(String pass) {
        if (pass.length() < 6)
            return false;

        boolean hasDigit = false, hasUpper = false;
        for (char ch : pass.toCharArray()) {
            if (Character.isDigit(ch))
                hasDigit = true;
            if (Character.isUpperCase(ch))
                hasUpper = true;
        }
        return hasDigit && hasUpper;
    }

    // Validate email
    static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    // Register new user
    static void register(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

         String password;
        while (true) {
            password = password("Enter password (min 6 chars, 1 digit, 1 uppercase): ", sc).trim();

            if (isValidPassword(password)) {
                break;
            } else {
                System.out.println("Weak password! Try again.");
            }
        }
        String email;
        while (true) {
            System.out.print("Enter email: ");
            email = sc.next().trim();
            if (isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid email! Must contain @ and .");
            }
        }
        System.out.print("Enter balance: rs. ");
        Double balance = sc.nextDouble();

        users[count] = new User(username, password, email);
        users[count].deposite(balance);  // sets the balance properly
        count++;

        System.out.println("User registered successfully!");
    }

    // Login user
    static void loginUser(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        String passlogin = password("Enter password: ", sc).trim();

        System.out.print("Enter email: ");
        String emaillogin = sc.next().trim();

        for (int i = 0; i < count; i++) {
            if (users[i].getUsername().equals(username) && users[i].getPassword().equals(passlogin)) {
                System.out.println("Your balance is: " + users[i].getBalance());
                System.out.println("Login successful! Welcome " + username);
                userMenu(sc, users[i]); // pass User object
                return;
            }
        }
        System.out.println("Invalid username or password!");
    }

    // User menu after login
    static void userMenu(Scanner sc, User user) {
        int choice;
        do {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account Details");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("Your balance: RS. " + user.getBalance());
                    break;
                case 2:
                    deposite(sc, user);
                    break;
                case 3:
                    withdraw(sc, user);
                    break;
                case 4:
                    viewAccountDetails(user);
                    break;
                case 5:
                    System.out.println("Logged out...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // Deposit money
    static void deposite(Scanner sc, User user) {
        System.out.print("Enter deposite amount: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            user.deposite(amount);
            System.out.println("Deposit successful! New balance: RS. " + user.getBalance());
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw money
    static void withdraw(Scanner sc, User user) {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        if (user.withdraw(amount)) {
            System.out.println("Withdrawal successful! New balance: RS. " + user.getBalance());
        } else {
            System.out.println("Invalid transaction! Check your balance.");
        }
    }

    // View account details
    static void viewAccountDetails(User user) {
        System.out.println("\n--- Account Details ---");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Balance: RS. " + user.getBalance());
    }
}
