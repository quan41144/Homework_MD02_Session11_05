package hwss1105.ra.presentation;

import hwss1105.ra.entity.Employee;
import hwss1105.ra.entity.EmployeeRole;
import hwss1105.ra.entity.Project;
import hwss1105.ra.entity.ProjectStatus;

import java.util.Arrays;
import java.util.Scanner;

public class ProjectManagement {
    private static final Employee[] arrEmp = new Employee[100];
    private static int empCount = 0;
    private static final Project[] arrProject = new Project[100];
    private static int projectCount = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("================ QUẢN LÝ DỰ ÁN =================");
            System.out.println("1. Quản lý nhân viên");
            System.out.println("2. Quản lý dự án");
            System.out.println("3. Thoát");
            System.out.println("================================================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    boolean isExist = false;
                    while (!isExist) {
                        System.out.println("================= QUẢN LÝ NHÂN VIÊN =================");
                        System.out.println("1. Thêm nhân viên");
                        System.out.println("2. Hiển thị danh sách nhân viên");
                        System.out.println("3. Cập nhật thông tin nhân viên");
                        System.out.println("4. Xóa nhân viên");
                        System.out.println("5. Tìm kiếm nhân viên theo tên");
                        System.out.println("6. Sắp xếp nhân viên theo lương giảm dần");
                        System.out.println("7. Thoát");
                        System.out.println("=====================================================");
                        System.out.print("Lựa chọn của bạn: ");
                        int choice2 = Integer.parseInt(scanner.nextLine());
                        switch (choice2) {
                            case 1:
                                Employee emp = new Employee("", "", (EmployeeRole) null, 0);
                                emp.inputData(scanner, Arrays.copyOf(arrEmp, empCount), empCount);
                                arrEmp[empCount++] = emp;
                                System.out.println("Added!");
                                break;
                            case 2:
                                if (empCount == 0) {
                                    System.out.println("List null!");
                                }
                                else {
                                    System.out.println("List of employees:");
                                }
                                for (int i = 0; i < empCount; i++) {
                                    arrEmp[i].displayData();
                                }
                                break;
                            case 3:
                                System.out.println("input id to update info");
                                String id3 = scanner.nextLine();
                                boolean foundEmp3 = false;
                                for (int i = 0; i < empCount; i++) {
                                    if (arrEmp[i].getEmployeeId().equals(id3)) {
                                        System.out.println("New Info:");
                                        arrEmp[i].inputData(scanner, Arrays.copyOf(arrEmp, empCount), i);
                                        System.out.println("Updated!");
                                        foundEmp3 = true;
                                        break;
                                    }
                                }
                                if (!foundEmp3) System.err.println("This employee id not found");
                                break;
                            case 4:
                                System.out.println("input id to delete info");
                                String id4 = scanner.nextLine();
                                boolean deleted4 = false;
                                for (int i = 0; i < empCount; i++) {
                                    if (arrEmp[i].getEmployeeId().equals(id4)) {
                                        for (int j = i; j < empCount-1; j++) {
                                            arrEmp[j] = arrEmp[j+1];
                                        }
                                        arrEmp[empCount - 1] = null;
                                        empCount--;
                                        System.out.println("Deleted!");
                                        deleted4 = true;
                                        break;
                                    }
                                }
                                if (!deleted4) System.err.println("This employee id not found");
                                break;
                            case 5:
                                System.out.println("input name to find info");
                                String name5 = scanner.nextLine();
                                for (int i = 0; i < empCount; i++) {
                                    if (arrEmp[i].getEmployeeName().toLowerCase().contains(name5.toLowerCase())) {
                                        arrEmp[i].displayData();
                                    }
                                }
                                break;
                            case 6:
                                for (int i = 0; i < empCount-1; i++) {
                                    for (int j = i + 1; j < empCount; j++) {
                                        if (arrEmp[i].getSalary() < arrEmp[j].getSalary()) {
                                            Employee temp = arrEmp[i];
                                            arrEmp[i] = arrEmp[j];
                                            arrEmp[j] = temp;
                                        }
                                    }
                                }
                                System.out.println("Sort!");
                                break;
                            case 7:
                                System.out.println("Kết thúc!");
                                isExist = true;
                                break;
                            default:
                                System.out.println("Invalid choice, Try again!");
                        }
                    }
                    break;
                case 2:
                    boolean isExist2 = false;
                    while (!isExist2) {
                        System.out.println("================ QUẢN LÝ DỰ ÁN =================");
                        System.out.println("1. Thêm dự án");
                        System.out.println("2. Hiển thị danh sách dự án");
                        System.out.println("3. Cập nhật thông tin dự án");
                        System.out.println("4. Xóa dự án (chỉ khi chưa có nhân viên tham gia)");
                        System.out.println("5. Thêm nhân viên vào dự án");
                        System.out.println("6. Tìm dự án theo tên");
                        System.out.println("7. Thống kê số lượng nhân viên theo vai trò trong từng dự án");
                        System.out.println("8. Tìm dự án đang chạy và gắn kết thúc nhất");
                        System.out.println("9. Thoát");
                        System.out.println("=================================================");
                        System.out.print("Lựa chọn của bạn: ");
                        int choice3 = Integer.parseInt(scanner.nextLine());
                        switch (choice3) {
                            case 1:
                                Project pro = new Project();
                                pro.inputData(scanner, Arrays.copyOf(arrProject, projectCount), projectCount);
                                arrProject[projectCount++] = pro;
                                System.out.println("Added!");
                                break;
                            case 2:
                                if (projectCount == 0) {
                                    System.out.println("List null!");
                                }
                                else {
                                    System.out.println("List of projects:");
                                }
                                for (int i = 0; i < projectCount; i++) {
                                    arrProject[i].displayData();
                                }
                                break;
                            case 3:
                                System.out.println("Input id to update project");
                                String idProj3 = scanner.nextLine();
                                boolean foundProj3 = false;
                                for (int i = 0; i < projectCount; i++) {
                                    if (arrProject[i].getProjectId().equals(idProj3)) {
                                        arrProject[i].inputData(scanner, Arrays.copyOf(arrProject, projectCount), i);
                                        foundProj3 = true;
                                        break;
                                    }
                                }
                                if (!foundProj3) System.err.println("This project id not found");
                                break;
                            case 4:
                                System.out.println("Input id to delete project");
                                String idProj4 = scanner.nextLine();
                                boolean deletedProj4 = false;
                                for (int i = 0; i < projectCount; i++) {
                                    if (arrProject[i].getProjectId().equals(idProj4)) {
                                        if (arrProject[i].getEmployees() != null && arrProject[i].getEmployees().length > 0) {
                                            System.out.println("This project can not be deleted!");
                                            deletedProj4 = true;
                                            break;
                                        }
                                        for (int j = i; j < projectCount-1; j++) {
                                            arrProject[j] = arrProject[j+1];
                                        }
                                        arrProject[projectCount - 1] = null;
                                        projectCount--;
                                        System.out.println("Deleted!");
                                        deletedProj4 = true;
                                        break;
                                    }
                                }
                                if (!deletedProj4) System.err.println("This project id not found");
                                break;
                            case 5:
                                System.out.println("input id to add employee");
                                String id5 = scanner.nextLine();
                                int pIndex = -1;
                                for (int i = 0; i < projectCount; i++) {
                                    if (arrProject[i].getProjectId().equals(id5)) {
                                        pIndex = i;
                                        break;
                                    }
                                }
                                if (pIndex == -1) {
                                    System.out.println("This project id not found");
                                    break;
                                }
                                System.out.println("input id emp to add");
                                String ide5 = scanner.nextLine();
                                Employee selectedEmp = null;
                                for (int i = 0; i < empCount; i++) {
                                    if (arrEmp[i].getEmployeeId().equals(ide5)) {
                                        selectedEmp = arrEmp[i];
                                        break;
                                    }
                                }
                                if (selectedEmp == null) {
                                    System.out.println("Employee id not found in system!");
                                    break;
                                }
                                Employee[] currentEmp = arrProject[pIndex].getEmployees();
                                int curlen = (currentEmp == null) ? 0 : currentEmp.length;
                                boolean isExistInProject = false;
                                for (int i = 0; i < curlen; i++) {
                                    if (currentEmp[i].getEmployeeId().equals(ide5)) {
                                        isExistInProject = true;
                                        break;
                                    }
                                }

                                if (isExistInProject) {
                                    System.out.println("Employee already in this project!");
                                } else {
                                    Employee[] newEmps = new Employee[curlen + 1];
                                    if (currentEmp != null) {
                                        System.arraycopy(currentEmp, 0, newEmps, 0, curlen);
                                    }
                                    newEmps[curlen] = selectedEmp;
                                    arrProject[pIndex].setEmployees(newEmps);
                                    System.out.println("Added " + selectedEmp.getEmployeeName() + " to project!");
                                }
                                break;
                            case 6:
                                System.out.println("input name project to search");
                                String searchName = scanner.nextLine();
                                boolean isFound = false;
                                for (int i = 0; i < projectCount; i++) {
                                    if (arrProject[i].getProjectName().toLowerCase().contains(searchName.toLowerCase())) {
                                        arrProject[i].displayData();
                                        isFound = true;
                                    }
                                }
                                if (!isFound) {
                                    System.out.println("This project name not found");
                                }
                                break;
                            case 7:
                                if (projectCount == 0) {
                                    System.out.println("List null!");
                                    break;
                                }
                                for (int i  = 0; i < projectCount; i++) {
                                    Project p = arrProject[i];
                                    System.out.println("ProjectName: " +  p.getProjectName() + ":");
                                    int dev = 0, tester = 0, pm = 0, ba = 0;
                                    Employee[] emps = p.getEmployees();
                                    if (emps != null) {
                                        for (Employee e : emps) {
                                            if (e != null && e.getRole() != null) {
                                                switch (e.getRole()) {
                                                    case DEV: dev++; break;
                                                    case TESTER: tester++; break;
                                                    case PM: pm++; break;
                                                    case BA: ba++; break;
                                                }
                                            }
                                        }
                                    }
                                    System.out.println("DEV: " + dev + ", TESTER: " + tester + ", PM: " + pm + ", BA: " + ba);
                                }
                                break;
                            case 8:
                                Project closingSoon = null;
                                for (int i = 0; i < projectCount; i++) {
                                    if (arrProject[i].getStatus() == ProjectStatus.RUNNING) {
                                        if (closingSoon == null || arrProject[i].getEndDate().isBefore(closingSoon.getEndDate())) {
                                            closingSoon = arrProject[i];
                                        }
                                    }
                                }
                                if (closingSoon == null) {
                                    System.out.println("This project status RUNNING not found");
                                }
                                else {
                                    System.out.println("The project is running:");
                                    System.out.println("name: " + closingSoon.getProjectName() + ", id: " + closingSoon.getProjectId() + ", endDate: " + closingSoon.getEndDate());
                                }
                                break;
                            case 9:
                                System.out.println("Kết thúc.");
                                isExist2 = true;
                                break;
                            default:
                                System.out.println("Invalid input!");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Thoát chương trình.");
                    System.exit(0);
            }
        }
    }
}
