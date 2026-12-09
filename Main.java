
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Manager Login Section
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!user.equals("admin") || !pass.equals("1234")) {
            System.out.println("Invalid Login!");
            sc.close();   // closes the Scanner option because we does not need it
            return;   // it will terminate the main method and stop the program
        
        }else{

        System.out.println("Login Successful!");
        }

        PetrolPump pump = new PetrolPump();   // it will create the object of petrol pump class

        int choice = 0;

        while (choice != 8) {

            System.out.println("\n- - - - - PETROL PUMP MENU - - - - - ");
            System.out.println("1. View Fuel Stock");
            System.out.println("2. Update Fuel Stock");
            System.out.println("3. Record Fuel Sale");
            System.out.println("4. Add Fuel Purchase");
            System.out.println("5. Expense Management");
            System.out.println("6. Transaction History");
            System.out.println("7. Daily Sales Report");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();    // it will only accept integer from the kyeboard

            switch (choice) {
                case 1:
                    pump.viewFuelStock();  // it will call the method that will display the current stock of petrol and diesel
                    break;   // it will stop the current switch case 
                case 2:
                    pump.updateFuelStock(sc);  //it will call the main method along iwth the user input
                    break;
                case 3:
                    pump.recordFuelSale(sc);   //it will call the fuel sale method that will ask for type like petrol and diesel and its quantity
                    break;
                case 4:
                    pump.managePurchases(sc);  // it will call the fuel pucharse method 
                    break;
                case 5:
                    pump.manageExpenses(sc);  // it will call the manage expenses method , in that we can add small expenses like food bills for staff, personal expense, repairing expense etc
                    break;
                case 6:
                    pump.viewTransactionHistory();  // it will call the Transaction history methodd
                    break;
                case 7:
                    pump.generateDailyReport();   // it will call the daily report method and will Displays petrol sales, diesel sales, total sales, purchases, expenses and available stock.
                    break;
                case 8:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
