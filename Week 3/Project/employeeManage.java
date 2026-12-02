import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Department: " + department + " | Salary: " + salary);
    }
}

public class employeeManage {
    private static final String FILE_NAME = "employees.txt";
    private static ArrayList<Employee> employees = new ArrayList<>();

    public static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                writer.write(emp.toFileString());
                writer.newLine();
            }
            System.out.println("Data saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        employees.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String department = parts[2].trim();
                    double salary = Double.parseDouble(parts[3].trim());
                    employees.add(new Employee(id, name, department, salary));
                }
            }
            System.out.println("Loaded " + employees.size() + " employee(s) from " + FILE_NAME);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        int choice = 0;

        while (choice != 5) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Save to File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("\nEnter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine().trim();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        if (id <= 0 || salary < 0 || name.isEmpty() || department.isEmpty()) {
                            System.out.println("Error: Invalid employee details.");
                        } else {
                            employees.add(new Employee(id, name, department, salary));
                            saveToFile();
                            System.out.println("Employee added successfully!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Invalid number format! Employee not added.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        System.out.println("\n--- Employee Records ---");
                        for (Employee emp : employees) {
                            emp.display();
                        }
                    }
                    break;

                case 3:
                    try {
                        System.out.print("\nEnter Employee ID to search: ");
                        int searchId = sc.nextInt();
                        sc.nextLine();

                        boolean found = false;
                        for (Employee emp : employees) {
                            if (emp.getId() == searchId) {
                                emp.display();
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Employee with ID " + searchId + " not found.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Please enter a valid numeric ID.");
                        sc.nextLine();
                    }
                    break;

                case 4:
                    saveToFile();
                    break;

                case 5:
                    saveToFile();
                    System.out.println("Thank you for using Employee Management System.");
                    break;

                default:
                    System.out.println("Invalid selection! Please enter a number between 1 and 5.");
                    break;
            }
        }

        sc.close();
    }
}
