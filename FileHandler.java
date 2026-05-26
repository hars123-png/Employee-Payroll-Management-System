import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "employees.txt";

    // Save employees to file
    public static void saveEmployees(List<Employee> employees) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Employee emp : employees) {
                bw.write(emp.toString());
                bw.newLine();
            }

            System.out.println("Employee data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load employees from file
    public static List<Employee> loadEmployees() {

        List<Employee> employees = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return employees;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Employee emp = new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        Double.parseDouble(data[5])
                );

                employees.add(emp);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return employees;
    }
}
