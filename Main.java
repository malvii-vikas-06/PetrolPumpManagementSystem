
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Manager Login
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!user.equals("admin") || !pass.equals("1234")) {
            System.out.println("Invalid Login!");
            sc.close();
            return;
        }

        System.out.println("Login Successful!");

        PetrolPump pump = new PetrolPump();

        int choice = 0;

        while (choice != 9) {

            System.out.println("\n--- PETROL PUMP MENU ---");
            System.out.println("1. View Fuel Stock");
            System.out.println("2. Update Fuel Stock");
            System.out.println("3. Record Fuel Sale");
            System.out.println("4. Add Fuel Purchase");
            System.out.println("5. Employee Management");
            System.out.println("6. Expense Management");
            System.out.println("7. Transaction History");
            System.out.println("8. Daily Sales Report");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    pump.viewFuelStock();
                    break;

                case 2:
                    pump.updateFuelStock(sc);
                    break;

                case 3:
                    pump.recordFuelSale(sc);
                    break;

                case 4:
                    pump.managePurchases(sc);
                    break;

                case 5:
                    pump.manageEmployees(sc);
                    break;

                case 6:
                    pump.manageExpenses(sc);
                    break;

                case 7:
                    pump.viewTransactionHistory();
                    break;

                case 8:
                    pump.generateDailyReport();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
