import java.util.ArrayList;
import java.util.Scanner;

public class PetrolPump {
    private Petrol petrol = new Petrol(5000.0, 105.0, 500.0);
    private Diesel diesel = new Diesel(4000.0, 95.0, 500.0);
    private ArrayList<Sale> salesList = new ArrayList<Sale>();
    private ArrayList<String> purchaseList = new ArrayList<String>();
    private ArrayList<Employee> employeeList = new ArrayList<Employee>();
    private ArrayList<String> expenseList = new ArrayList<String>();
    private double totalExpenses = 0;
    private int nextBillNo = 1001;

    // 1. View Fuel Stock
    public void viewFuelStock() {
        System.out.println("\n--- CURRENT FUEL STOCK ---");
        petrol.displayPetrolInfo();
        diesel.displayDieselInfo();
        checkLowStock();
    }

    public void checkLowStock() {
        if (petrol.isLowStock()) {
            System.out.println("WARNING: Petrol stock is low (" + petrol.getStock() + " L)!");
        }
        if (diesel.isLowStock()) {
            System.out.println("WARNING: Diesel stock is low (" + diesel.getStock() + " L)!");
        }
    }

    // 2. Update Fuel Stock, Price, or Minimum Limit
    public void updateFuelStock(Scanner sc) {
        System.out.println("\n1. Petrol  2. Diesel");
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

        System.out.println("1. Set Stock  2. Update Price  3. Set Min Limit");
        System.out.print("Select option: ");
        int opt = sc.nextInt();
        System.out.print("Enter new value: ");
        double val = sc.nextDouble();

        if (val <= 0) {
            System.out.println("Value must be greater than 0!");
            return;
        }

        if (opt == 1) {
            fuel.setStock(val);
        } else if (opt == 2) {
            fuel.setPricePerLitre(val);
        } else if (opt == 3) {
            fuel.setMinStock(val);
        } else {
            System.out.println("Invalid option!");
            return;
        }

        System.out.println(fuel.getFuelType() + " updated successfully!");
        checkLowStock();
    }

    // 3. Record Fuel Sale
    public void recordFuelSale(Scanner sc) {
        System.out.println("\n1. Petrol  2. Diesel");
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
        double qty = sc.nextDouble();

        if (qty <= 0 || qty > fuel.getStock()) {
            System.out.println("Invalid quantity or insufficient stock!");
            return;
        }

        fuel.deductStock(qty);
        Sale sale = new Sale(nextBillNo, fuel.getFuelType(), qty, fuel.getPricePerLitre());
        nextBillNo++;
        salesList.add(sale);
        sale.printBill();
        checkLowStock();
    }

    // 4. Fuel Purchase Management
    public void managePurchases(Scanner sc) {
        System.out.println("\n1. Add Purchase  2. View Purchases");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter supplier name: ");
            String supplier = sc.next();
            System.out.println("1. Petrol  2. Diesel");
            System.out.print("Select fuel: ");
            int f = sc.nextInt();
            System.out.print("Enter received litres: ");
            double qty = sc.nextDouble();

            Fuel fuel = (f == 1) ? petrol : diesel;
            fuel.addStock(qty);
            purchaseList.add("Supplier: " + supplier + " | " + fuel.getFuelType() + " | +" + qty + " L");
            System.out.println("Purchase added! New Stock: " + fuel.getStock() + " L");
        } else if (ch == 2) {
            System.out.println("\n--- PURCHASE RECORDS ---");
            for (String record : purchaseList) {
                System.out.println(record);
            }
        }
    }

    // 5. Employee Management
    public void manageEmployees(Scanner sc) {
        System.out.println("\n1. Add Employee  2. Display All  3. Search by ID");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            System.out.print("Enter Name: ");
            String name = sc.next();
            System.out.print("Enter Shift: ");
            String shift = sc.next();

            employeeList.add(new Employee(id, name, shift));
            System.out.println("Employee added!");
        } else if (ch == 2) {
            System.out.println("\n--- EMPLOYEE LIST ---");
            for (Employee emp : employeeList) {
                emp.displayEmployee();
            }
        } else if (ch == 3) {
            System.out.print("Enter ID to search: ");
            int searchId = sc.nextInt();
            for (Employee emp : employeeList) {
                if (emp.getId() == searchId) {
                    emp.displayEmployee();
                    return;
                }
            }
            System.out.println("Employee not found!");
        }
    }

    // 6. Expense Management
    public void manageExpenses(Scanner sc) {
        System.out.println("\n1. Record Expense  2. View Expenses");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter expense description: ");
            String desc = sc.next();
            System.out.print("Enter amount (Rs.): ");
            double amt = sc.nextDouble();

            expenseList.add(desc + " - Rs." + amt);
            totalExpenses += amt;
            System.out.println("Expense recorded!");
        } else if (ch == 2) {
            System.out.println("\n--- DAILY EXPENSES ---");
            for (String exp : expenseList) {
                System.out.println(exp);
            }
            System.out.println("Total Expenses: Rs." + totalExpenses);
        }
    }

    // 7. Transaction History
    public void viewTransactionHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        for (Sale s : salesList) {
            s.displayTransaction();
        }
    }

    // 8. Daily Sales Report
    public void generateDailyReport() {
        double petrolSold = 0;
        double dieselSold = 0;
        double totalSales = 0;

        for (Sale s : salesList) {
            if (s.getFuelType().equals("Petrol")) {
                petrolSold += s.getQuantity();
            } else {
                dieselSold += s.getQuantity();
            }
            totalSales += s.getTotalAmount();
        }

        System.out.println("\n===== DAILY SALES REPORT =====");
        System.out.println("Total Petrol Sold      : " + petrolSold + " L");
        System.out.println("Total Diesel Sold      : " + dieselSold + " L");
        System.out.println("Total Transactions     : " + salesList.size());
        System.out.println("Total Sales Amount     : Rs." + totalSales);
        System.out.println("Total Expenses         : Rs." + totalExpenses);
        System.out.println("Remaining Petrol Stock : " + petrol.getStock() + " L");
        System.out.println("Remaining Diesel Stock : " + diesel.getStock() + " L");
        System.out.println("==============================");
        checkLowStock();
    }
}