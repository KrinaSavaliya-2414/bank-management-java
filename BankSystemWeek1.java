import java.util.Scanner;
class BankSystemWeek1 {

        static String username[] = new String[100];
        static String password[] = new String[100];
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

    public static void register(Scanner sc) {

        sc.nextLine();
        System.out.println();

        System.out.print("Enter username for register: ");
        String uname = sc.nextLine(); 
        
        System.out.print("Enter Password for register: ");
        String pass = sc.nextLine(); 

        System.out.print("Enter balance: rs. ");
        Double bala = sc.nextDouble();

        username[count] = uname;
        password[count] = pass;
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

        System.out.print("Enter password for login: ");
        String passlogin = sc.nextLine();

        boolean flag = false;

        for(int i=0; i<count; i++){
            if(username[i].equals(unamelogin) && password[i].equals(passlogin)){
                System.out.println("Your balance is: rs. "+balance[i]);
                flag = true;
                break;
            }
        }        

        if(flag){
            System.out.println("Login succesfully");
        }
        else{
            System.out.println("Invalid username and password!");
        }
        System.out.println();
    }
}