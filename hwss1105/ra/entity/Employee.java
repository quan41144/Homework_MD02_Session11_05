package hwss1105.ra.entity;

import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private EmployeeRole role;
    private double salary;
    public Employee(String id, String name, String role, double salary) {
        this.employeeId = id;
        this.employeeName = name;
        this.role = EmployeeRole.valueOf(role.toUpperCase());
        this.salary = salary;
    }
    public Employee(String employeeId, String employeeName, EmployeeRole role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public EmployeeRole getRole() {
        return role;
    }

    public void setRole(EmployeeRole role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {
        employeeId = inputEmpID(scanner, arrEmp, index);
        employeeName = inputEmpName(scanner, arrEmp, index);
        role = inputEmpRole(scanner);
        salary = inputEmpSalary(scanner);
    }
    private String inputEmpID(Scanner scanner,  Employee[] arrEmp, int index) {
        String id = null;
        do {
            System.out.println("Enter employee ID");
            id = scanner.nextLine();
            if (id.isEmpty()) {
                System.out.println("Employee ID is empty");
            }
            else if (id.length() != 5) {
                System.out.println("Invalid ID, ID must has 5 chars");
            }
            else if (!id.startsWith("E")) {
                System.out.println("Invalid ID, ID must start with E");
            }
            else if (existedEmpID(id, arrEmp, index)) {
                System.out.println("Employee ID " + id + " already exists");
            }
            else {
                return id;
            }
        }while (true);
    }
    private boolean existedEmpID(String employeeId,  Employee[] arrEmp, int index) {
        for (int i = 0; i < arrEmp.length; i++) {
            if (i != index && arrEmp[i] != null && arrEmp[i].getEmployeeId().equals(employeeId)) return true;
        }
        return false;
    }
    private String inputEmpName(Scanner scanner,  Employee[] arrEmp, int index) {
        String name = null;
        do {
            System.out.println("Enter employee name");
            name = scanner.nextLine();
            if (name.isEmpty()) {
                System.out.println("Employee name is empty");
            }
            else if (name.length() < 6 || name.length() > 30) {
                System.out.println("Invalid name, name must contain 6 or 30 characters");
            }
            else if (existedEmpName(name, arrEmp, index)) {
                System.out.println("Employee name " + name + " already exists");
            }
            else {
                return name;
            }
        }while (true);
    }
    private boolean existedEmpName(String employeeName,  Employee[] arrEmp, int index) {
        for (int i = 0; i < arrEmp.length; i++) {
            if (i != index && arrEmp[i] != null && arrEmp[i].getEmployeeName().equals(employeeName)) return true;
        }
        return false;
    }
    private EmployeeRole inputEmpRole(Scanner scanner) {
        String role;
        while (true) {
            System.out.println("Enter employee role (DEV, TESTER, PM, BA)");
            role = scanner.nextLine();
            if (!checkRole(role)) {
                System.out.println("Invalid role");
            }
            else {
                return EmployeeRole.valueOf(role.toUpperCase());
            }
        }
    }
    public static boolean checkRole(String role) {
        if (role == null) return false;
        String r = role.toUpperCase();
        return r.equals("DEV") || r.equals("TESTER") || r.equals("PM") || r.equals("BA");
    }

    private double inputEmpSalary(Scanner scanner) {
        while (true) {
            try {
                System.out.println("Enter employee salary");
                double s = Double.parseDouble(scanner.nextLine());
                if (s > 0) return s;
                System.out.println("Salary must > 0");
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid salary");
            }
        }
    }
    public void displayData() {
        System.out.println("============ EMPLOYEE INFO ============");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Role: " + role);
        System.out.println("Salary: " + salary);
    }
}
