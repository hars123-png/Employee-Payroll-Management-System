import java.io.Serializable;

public class Employee implements Serializable {
    
//variables are created to store employee details such as id, name, department, basic salary, bonus, and deductions.

    private int id;
    private String name;
    private String department;
    private double basicSalary;
    private double bonus;
    private double deductions;

// this constructor is used to initialize the employee object with the provided details.

    public Employee(int id, String name, String department, double basicSalary, double bonus, double deductions) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.deductions = deductions;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public double getBasicSalary() {
        return basicSalary;
    }
    public double getBonus() {
        return bonus;
    }
    public double getDeductions() {
        return deductions;
    }

    //seters

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    
    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }



    //Salary Calculation

    public double calculateNetSalary() {
        return basicSalary + bonus - deductions;
    }



    //payslip

    public void generatePaySlip() {
        System.out.println("\n========== PAYSLIP ==========");
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + calculateNetSalary());
        System.out.println("=============================\n");
    }


    //store data in file format
    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + basicSalary + "," + bonus + "," + deductions;
    }   
}
