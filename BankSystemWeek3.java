import java.util.Scanner;
class BankSystemWeek3 {

	// 2D array for user details: [userIndex][0]=username,[1]=password,[2]=email
        static String[][] userDetails = new String[100][3];
        static double balance[] = new double[100];
        static int count=0;
        // static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("---Menu---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            //Choice
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    register(sc);
                    break;
                
                case 2:
                    loginuser(sc);
                    break;

                case 3:
                    System.out.println("Exit program...");
                    return;

                default:
                    System.out.println("Invalid input...");
                    break;
            }

        } while (choice!=3);

    }

    // password

    static String password(String p,Scanner sc){
        System.out.print(p);
        return sc.next();  // read full password
    }

    // Validate Password 

    static boolean isValidPassword(String pass) {
        if (pass.length() < 6) return false;

        boolean hasDigit = false, hasUpper = false;
        for (char ch : pass.toCharArray()) {
            if (Character.isDigit(ch)) hasDigit = true;
            if (Character.isUpperCase(ch)) hasUpper = true;
        }
        return hasDigit && hasUpper;
    }

    // Validate email
    static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static void register(Scanner sc) {

        sc.nextLine();
        System.out.println();

        System.out.print("Enter username for register: ");
        String uname = sc.nextLine(); 
        
        String pass;
        while (true) {
            pass = password("Enter password (min 6 chars, 1 digit, 1 uppercase): ", sc).trim();

            if (isValidPassword(pass)) {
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
        Double bala = sc.nextDouble();

        userDetails[count][0] = uname;
        userDetails[count][1] = pass;
	    userDetails[count][2] = email;
        balance[count] = bala;
        count++;

        System.out.println("Registration successful!");
        System.out.println();

    }

    public static void loginuser(Scanner sc){

        sc.nextLine();
        System.out.println();

        System.out.print("Enter username for login: ");
        String unamelogin = sc.nextLine();

        String passlogin = password("Enter password: ", sc).trim();

	    System.out.print("Enter email: ");
        String emaillogin = sc.next().trim();

        boolean flag = false;

        for(int i=0; i<count; i++){
            if(userDetails[i][0].equals(unamelogin) && userDetails[i][1].equals(passlogin) && userDetails[i][2].equals(emaillogin)){
                System.out.println("Your balance is: "+balance[i]);
                flag = true;
		        userMenu(sc,i);// pass user index
	            return;
            }
        }        

        if(flag){
            System.out.println("Login successfully! Welcome"+unamelogin);
        }
        else{
            System.out.println("Invalid username and password!");
        }
        System.out.println();
    }

    //After login, show user menu
    public static void userMenu(Scanner sc,int userIndex){
	 int choice;   
	do{
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Deposite Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Show Balance");
            System.out.println("4. View Account Details");
            System.out.println("5. Logout");
            System.out.println("Enter your choice: ");

		    //Choice
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    deposite(sc,userIndex);
                    break;
                
                case 2:
                    withdraw(sc,userIndex);
                    break;
			
		case 3:
                    System.out.println("Your Balance is: "+balance[userIndex]);
                    break;

		case 4:
		    viewAccountDetails(userIndex);
		    break;

                case 5:
                    System.out.println("Logged out program...");
                    return;

                default:
                    System.out.println("Invalid input...");
                    break;
            }
	    }while (choice!=5);
    }	

    // Deposite Function
    public static void deposite(Scanner sc,int userIndex){
	System.out.print("Enter Deposite Amount: ");
	double amount = sc.nextDouble();

	if(amount > 0){
	     balance[userIndex] += amount;
	     System.out.println("Deposit Successful! New Balance: rs. "+balance[userIndex]);
	}
	else{
	     System.out.println("Invalid amount! Must be Greater than 0.");
	}
    } 


    // Withdraw Function
    public static void withdraw(Scanner sc,int userIndex){
	System.out.print("Enter Withdrawal Amount: ");
	double amount = sc.nextDouble();

	if(amount > 0 && amount <= balance[userIndex]){
	     balance[userIndex] -= amount;
	     System.out.println("Withdrawal Successful! New Balance: rs. "+balance[userIndex]);
	}
	else{
	     System.out.println("Invalid Transaction! Check your balance.");
	}
    }

    // View Account Details
    public static void viewAccountDetails(int userIndex) {
        System.out.println("\n--- Account Details ---");
        System.out.println("Username: " + userDetails[userIndex][0]);
        System.out.println("Email: " + userDetails[userIndex][2]);
        System.out.println("Balance: " + balance[userIndex]);
    }
}