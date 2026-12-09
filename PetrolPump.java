
import java.util.ArrayList;
import java.util.Scanner;

public class PetrolPump {

    Petrol petrol = new Petrol(5000, 105, 500);
    Diesel diesel = new Diesel(4000, 95, 500);

    ArrayList<Sale> salesList = new ArrayList<Sale>();
    ArrayList<String> purchaseList = new ArrayList<String>();
    ArrayList<Employee> employeeList = new ArrayList<Employee>();
    ArrayList<String> expenseList = new ArrayList<String>();

    double totalExpenses = 0;
    double totalPurchaseAmount = 0;
    double petrolPurchased = 0;
    double dieselPurchased = 0;

    int nextBillNo = 1;

    // It will Display the current Stock of petrol & diesel
    public void viewFuelStock() {
        System.out.println("\n--- FUEL STOCK ---");
        petrol.displayPetrolInfo();
        diesel.displayDieselInfo();
        checkLowStock();
    }

    // it will check if petrol or diesel stock is low
    public void checkLowStock() {
        if (petrol.isLowStock()) {
            System.out.println("Petrol stock is low!");
        }

        if (diesel.isLowStock()) {
            System.out.println("Diesel stock is low!");
        }
    }

    // This method will update the fuel stock, price and minimum stock
    public void updateFuelStock(Scanner sc) {
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.print("Select fuel: ");
        int choice = sc.nextInt();

        Fuel fuel;

        if (choice == 1) {
            fuel = petrol;
        } else if (choice == 2) {
            fuel = diesel;
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.println("1. Update Stock");
        System.out.println("2. Update Price");
        System.out.println("3. Update Minimum Stock");
        System.out.print("Enter choice: ");
        int option = sc.nextInt();

        System.out.print("Enter new value: ");
        double value = sc.nextDouble();

        if (value <= 0) {
            System.out.println("Invalid value!");
            return;
        }

        if (option == 1) {
            fuel.setStock(value);
        } else if (option == 2) {
            fuel.setPricePerLitre(value);
        } else if (option == 3) {
            fuel.setStock(value);
        } else {
            System.out.println("Invalid option!");
            return;
        }

        System.out.println("Updated successfully!");
        checkLowStock();
    }

    // This method will record fuel sales and calculates the customer bill
    public void recordFuelSale(Scanner sc) {
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.print("Select fuel: ");
        int choice = sc.nextInt();

        Fuel fuel;

        if (choice == 1) {
            fuel = petrol;
        } else if (choice == 2) {
            fuel = diesel;
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.print("Enter quantity: ");
        double quantity = sc.nextDouble();

        if (quantity <= 0 || quantity > fuel.getStock()) {
            System.out.println("Not enough stock!");
            return;
        }

        // Deduct sold quantity from available stock
        fuel.deductStock(quantity);

        // Create bill and calculate total amount
        Sale sale = new Sale(nextBillNo, fuel.getFuelType(), quantity, fuel.getPricePerLitre());

        salesList.add(sale);
        nextBillNo++;

        sale.printBill();
        checkLowStock();
    }

    // This method adds fuel purchases and calculates purchase amount
    public void managePurchases(Scanner sc) {
        System.out.println("1. Add Purchase");
        System.out.println("2. View Purchases");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            sc.nextLine();

            System.out.print("Enter supplier name: ");
            String name = sc.nextLine();

            System.out.println("1. Petrol");
            System.out.println("2. Diesel");
            System.out.print("Select fuel: ");
            int f = sc.nextInt();

            Fuel fuel;

            if (f == 1) {
                fuel = petrol;
            } else if (f == 2) {
                fuel = diesel;
            } else {
                System.out.println("Invalid fuel!");
                return;
            }

            System.out.print("Enter quantity in litres: ");
            double quantity = sc.nextDouble();

            System.out.print("Enter purchase rate per litre: ");
            double rate = sc.nextDouble();

            if (quantity <= 0 || rate <= 0) {
                System.out.println("Invalid quantity or rate!");
                return;
            }

            // Calculate total purchase amount
            double amount = quantity * rate;

            // Add purchased fuel to available stock
            fuel.addStock(quantity);

            // Update total purchase records
            totalPurchaseAmount = totalPurchaseAmount + amount;

            if (f == 1) {
                petrolPurchased = petrolPurchased + quantity;
            } else {
                dieselPurchased = dieselPurchased + quantity;
            }

            // Store complete purchase details
            purchaseList.add("Supplier: " + name +
                    " | Fuel: " + fuel.getFuelType() +
                    " | Quantity: " + quantity + " L" +
                    " | Rate: Rs." + rate +
                    " | Amount: Rs." + amount);

            System.out.println("\n--- PURCHASE SUCCESSFUL ---");
            System.out.println("Fuel: " + fuel.getFuelType());
            System.out.println("Quantity: " + quantity + " L");
            System.out.println("Rate: Rs." + rate);
            System.out.println("Total Purchase Amount: Rs." + amount);
            System.out.println("Updated Stock: " + fuel.getStock() + " L");

        } else if (choice == 2) {
            // Display all purchase records
            System.out.println("\n--- PURCHASE RECORDS ---");

            for (String p : purchaseList) {
                System.out.println(p);
            }

            System.out.println("\nPetrol Purchased: " + petrolPurchased + " L");
            System.out.println("Diesel Purchased: " + dieselPurchased + " L");
            System.out.println("Total Purchase Amount: Rs." + totalPurchaseAmount);

        } else {
            System.out.println("Invalid choice!");
        }
    }

    // This method adds, displays and searches employee records
    public void manageEmployees(Scanner sc) {
        System.out.println("1. Add Employee");
        System.out.println("2. Display Employees");
        System.out.println("3. Search Employee");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Shift: ");
            String shift = sc.next();

            // Create and store employee object
            Employee e = new Employee(id, name, shift);
            employeeList.add(e);

            System.out.println("Employee added!");

        } else if (choice == 2) {
            // Display all employees
            for (Employee e : employeeList) {
                e.displayEmployee();
            }

        } else if (choice == 3) {
            // Search employee using employee ID
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            for (Employee e : employeeList) {
                if (e.getId() == id) {
                    e.displayEmployee();
                    return;
                }
            }

            System.out.println("Employee not found!");

        } else {
            System.out.println("Invalid choice!");
        }
    }

    // This method adds expenses and calculates total expenses
    public void manageExpenses(Scanner sc) {
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            sc.nextLine();

            System.out.print("Enter description: ");
            String desc = sc.nextLine();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Invalid amount!");
                return;
            }

            // Store expense record and update total
            expenseList.add(desc + " - Rs." + amount);
            totalExpenses = totalExpenses + amount;

            System.out.println("Expense added successfully!");
            System.out.println("New Expense: Rs." + amount);
            System.out.println("Total Expenses: Rs." + totalExpenses);

        } else if (choice == 2) {
            // Display all expenses and their total amount
            System.out.println("\n--- EXPENSE RECORDS ---");

            for (String e : expenseList) {
                System.out.println(e);
            }

            System.out.println("-----------------------");
            System.out.println("Total Expenses: Rs." + totalExpenses);

        } else {
            System.out.println("Invalid choice!");
        }
    }

    // This method displays all previous customer transactions
    public void viewTransactionHistory() {
        System.out.println("--- TRANSACTION HISTORY ---");

        for (Sale s : salesList) {
            s.displayTransaction();
        }
    }

    // This method calculates separate petrol and diesel sales
    public void generateDailyReport() {
        double petrolSold = 0;
        double dieselSold = 0;
        double petrolSales = 0;
        double dieselSales = 0;
        double totalSales = 0;

        // Calculate fuel quantity and amount from all sales
        for (Sale s : salesList) {
            if (s.getFuelType().equals("Petrol")) {
                petrolSold = petrolSold + s.getQuantity();
                petrolSales = petrolSales + s.getTotalAmount();
            } else {
                dieselSold = dieselSold + s.getQuantity();
                dieselSales = dieselSales + s.getTotalAmount();
            }

            totalSales = totalSales + s.getTotalAmount();
        }

        System.out.println("\n--- DAILY SALES REPORT ---");

        System.out.println("\n--- PETROL SALES ---");
        System.out.println("Petrol Sold: " + petrolSold + " L");
        System.out.println("Petrol Sales Amount: Rs." + petrolSales);

        System.out.println("\n--- DIESEL SALES ---");
        System.out.println("Diesel Sold: " + dieselSold + " L");
        System.out.println("Diesel Sales Amount: Rs." + dieselSales);

        System.out.println("\n--- TOTAL SUMMARY ---");
        System.out.println("Total Bills: " + salesList.size());
        System.out.println("Total Sales: Rs." + totalSales);
        System.out.println("Total Purchases: Rs." + totalPurchaseAmount);
        System.out.println("Total Expenses: Rs." + totalExpenses);

        System.out.println("\n--- CURRENT FUEL STOCK ---");
        System.out.println("Petrol Stock: " + petrol.getStock() + " L");
        System.out.println("Diesel Stock: " + diesel.getStock() + " L");

        checkLowStock();
    }
}
