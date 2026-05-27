import java.util.*;

public class PayrollService {

    private List<Employee> employees;

    public PayrollService() {
        employees = FileHandler.loadEmployees();
    }

    // Add Employee

    public void addEmployee(Employee emp) {

        employees.add(emp);
        FileHandler.saveEmployees(employees);

        System.out.println("Employee Added Successfully.");
    }

    // View Employees

    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee emp : employees) {

            System.out.println("--------------------------------");
            System.out.println("ID         : " + emp.getId());
            System.out.println("Name       : " + emp.getName());
            System.out.println("Department : " + emp.getDepartment());
            System.out.println("Net Salary : " + emp.calculateNetSalary());
        }
    }

    // Search Employee

    public Employee searchEmployee(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // Update Employee

    public void updateEmployee(int id, Scanner sc) {

        Employee emp = searchEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        emp.setName(sc.next());

        System.out.print("Enter New Department: ");
        emp.setDepartment(sc.next());

        System.out.print("Enter New Basic Salary: ");
        emp.setBasicSalary(sc.nextDouble());

        System.out.print("Enter Bonus: ");
        emp.setBonus(sc.nextDouble());

        System.out.print("Enter Deductions: ");
        emp.setDeductions(sc.nextDouble());

        FileHandler.saveEmployees(employees);

        System.out.println("Employee Updated Successfully.");
    }

    // Delete Employee

    public void deleteEmployee(int id) {

        Employee emp = searchEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        employees.remove(emp);

        FileHandler.saveEmployees(employees);

        System.out.println("Employee Deleted Successfully.");
    }

    // Generate Payslip

    public void generatePayslip(int id) {

        Employee emp = searchEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        emp.generatePaySlip();
    }
}


// used arraylist to store employee data in memory and file handling to persist data across sessions. The service provides methods to add, view, search, update, delete employees, and generate payslips.
// loops and conditionals are used to manage employee data and handle user interactions effectively.