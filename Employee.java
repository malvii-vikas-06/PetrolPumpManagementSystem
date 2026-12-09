
public class Employee {
    private int id;
    private String name;
    private String shift;

    // Constructor
    public Employee(int id, String name, String shift) {
        this.id = id;
        this.name = name;
        this.shift = shift;
    }

    // Get employee details
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getShift() {
        return shift;
    }

    // Display employee details
    public void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Shift: " + shift);
    }
}
