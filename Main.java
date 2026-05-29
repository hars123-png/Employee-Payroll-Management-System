import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PayrollService service = new PayrollService();

        int choice;

        do {

            System.out.println("\n====== EMPLOYEE PAYROLL SYSTEM ======");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Basic Salary: ");
                        double salary = sc.nextDouble();

                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();

                        System.out.print("Enter Deductions: ");
                        double deductions = sc.nextDouble();

                        Employee emp = new Employee(
                                id, name, dept,
                                salary, bonus, deductions
                        );

                        service.addEmployee(emp);

                        break;

                    case 2:

                        service.displayEmployees();

                        break;

                    case 3:

                        System.out.print("Enter Employee ID: ");
                        int searchId = sc.nextInt();

                        Employee found = service.searchEmployee(searchId);

                        if (found != null) {

                            System.out.println("\nEmployee Found:");
                            System.out.println("ID : " + found.getId());
                            System.out.println("Name : " + found.getName());
                            System.out.println("Department : " + found.getDepartment());

                        } else {
                            System.out.println("Employee not found.");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Employee ID to Update: ");
                        int updateId = sc.nextInt();

                        service.updateEmployee(updateId, sc);

                        break;

                    case 5:

                        System.out.print("Enter Employee ID to Delete: ");
                        int deleteId = sc.nextInt();

                        service.deleteEmployee(deleteId);

                        break;

                    case 6:

                        System.out.print("Enter Employee ID: ");
                        int payslipId = sc.nextInt();

                        service.generatePayslip(payslipId);

                        break;

                    case 7:

                        System.out.println("Exiting System...");
                        break;

                    default:

                        System.out.println("Invalid Choice.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Invalid Input. Please enter correct data.");
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}