package hwss1105.ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees;
    private ProjectStatus status;

    public Project() {}
    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee[] employees, ProjectStatus status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employees = employees;
        this.status = status;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
    public void inputData(Scanner scanner, Project[] arrProject, int index) {
        projectId = inputProjectID(scanner, arrProject, index);
        projectName = inputProjectName(scanner, arrProject, index);
        startDate = inputStartDate(scanner, arrProject, index);
        endDate = inputEndDate(scanner, arrProject, index);
        employees = inputEmployees(scanner, arrProject, index);
        status = inputProjectStatus(scanner);
    }
    private String inputProjectID(Scanner scanner, Project[] arrProject, int index) {
        String id = null;
        do {
            System.out.println("Enter Project ID");
            id = scanner.nextLine();
            if (id.isEmpty()) {
                System.out.println("Project ID is Empty");
            }
            else if (id.length() != 5) {
                System.out.println("Project ID must be 5 chars");
            }
            else if (!id.startsWith("P")) {
                System.out.println("Project ID must start with P");
            }
            else if (existedProjectID(id, arrProject, index)) {
                System.out.println("Project ID " +  id + " already exists");
            }
            else {
                return id;
            }
        }while (true);
    }
    private boolean existedProjectID(String id, Project[] arrProject, int index) {
        for (int i = 0; i < arrProject.length; i++) {
            if (i != index && arrProject[i] != null && arrProject[i].getProjectId().equals(id)) return true;
        }
        return false;
    }
    private String inputProjectName(Scanner scanner, Project[] arrProject, int index) {
        String name = null;
        do {
            System.out.println("Enter Project Name");
            name = scanner.nextLine();
            if (name.isEmpty()) {
                System.out.println("Project Name is Empty");
            }
            else if (name.length() < 10 || name.length() > 50) {
                System.out.println("Project Name must be 10 or 50 chars");
            }
            else if (existedProjectName(name,  arrProject, index)) {
                System.out.println("Project Name " +  name + " already exists");
            }
            else {
                return name;
            }
        }while (true);
    }
    private boolean existedProjectName(String name, Project[] arrProject, int index) {
        for (int i = 0; i < arrProject.length; i++) {
            if (i != index && arrProject[i] != null && arrProject[i].getProjectName().equals(name)) return true;
        }
        return false;
    }
    private LocalDate inputStartDate(Scanner scanner, Project[] arrProject, int index) {
        LocalDate startDate;
        do {
            try {
                System.out.println("Enter Project Start Date (dd/MM/yyyy)");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                startDate = LocalDate.parse(scanner.nextLine(), formatter);
                if (startDate.isBefore(LocalDate.now())) {
                    System.out.println("Project Start Date cannot be before today");
                }
                else {
                    return startDate;
                }
            } catch (Exception e) {
                System.out.println("Invalid date format");
            }
        }while (true);
    }
    private LocalDate inputEndDate(Scanner scanner, Project[] arrProject, int index) {
        LocalDate endDate;
        do {
            try {
                System.out.println("Enter Project End Date (dd/MM/yyyy)");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                endDate = LocalDate.parse(scanner.nextLine(), formatter);
                if (endDate.isBefore(startDate)) {
                    System.out.println("Project End Date cannot be before start date");
                } else {
                    return endDate;
                }
            } catch (Exception e) {
                System.out.println("Invalid date format");
            }
        }while (true);
    }
    private Employee[] inputEmployees(Scanner scanner, Project[] arrProject, int index) {
        Employee[] employees;
        int n = 0;
        while (true) {
            try {
                System.out.println("Enter number of employees");
                n = Integer.parseInt(scanner.nextLine());
                if (n >= 0) break;
            } catch (Exception e) {
                System.out.println("Invalid number");
            }
        }
        employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter employee " + (i + 1) + " id: ");
            String id = scanner.nextLine();
            System.out.println("Enter employee " + (i + 1) + " name: ");
            String name = scanner.nextLine();
            String role;
            do {
                System.out.println("Enter employee " + (i + 1) + " role (DEV, TESTER, PM, BA): ");
                role = scanner.nextLine();
                if (!Employee.checkRole(role)) {
                    System.out.println("Invalid role");
                }
                else {
                    break;
                }
            }while (true);
            double salary = 0;
            while (true) {
                try {
                    System.out.println("Enter employee " + (i + 1) + " salary: ");
                    salary = Double.parseDouble(scanner.nextLine());
                    if (salary > 0) break;
                } catch (Exception e) {
                    System.out.println("Invalid salary");
                }
            }
            employees[i] = new Employee(id, name, role, salary);
        }
        return employees;
    }
    private ProjectStatus inputProjectStatus(Scanner scanner) {
        String projectStatus;
        do {
            System.out.println("Project Status (PLANNING, RUNNING, FINISHED)");
            projectStatus = scanner.nextLine();
            if (!checkProjectStatus(projectStatus)) {
                System.out.println("Invalid project status");
            }
            else {
                return ProjectStatus.valueOf(projectStatus.toUpperCase());
            }
        }while (true);
    }
    public static boolean checkProjectStatus(String projectStatus) {
        if (projectStatus == null) return false;
        String p = projectStatus.toUpperCase();
        return p.equals("PLANNING") || p.equals("RUNNING") || p.equals("FINISHED");
    }
    public void displayData() {
        System.out.println("============ PROJECT INFO ============");
        System.out.println("Employee ID: " + projectId);
        System.out.println("Employee Name: " + projectName);
        System.out.println("Start Date: " + startDate + ", End Date: " + endDate);
        System.out.println("List Employees:");
        for (Employee employee : employees) {
            employee.displayData();
        }
        System.out.println("Status: " + status);
    }
}
