
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Manager extends Person implements Serializable {

    static ArrayList<Employee> employeesList = new ArrayList<Employee>();
    static File employeeFile = new File("Employees.txt");
    String empId, empName, empPassword, empPhoneNumber, empEmail;
    int empType = -1, empStatus = -1;
    boolean status;
    String tempID, str;
    int holidayCount = 0;

    Manager(String id, String Name, String Password, String phoneNumber, String email, boolean status) {
        super(id, Name, Password, phoneNumber, email, status);
    }

    public void managerInterFace() {
        Main.loop = true;
        filesAndHelpers.readList(employeeFile);
        System.out.println("<<<<(:        | Manager |         :)>>>>");
        System.out.println(" 1- Add Employee.                       ");
        System.out.println(" 2- Update Employee.                    ");
        System.out.println(" 3- Delete Employee.                    ");
        System.out.println(" 4- Search About Employee.              ");
        System.out.println(" 5- Report About Employee.              ");
        System.out.println(" 6- Report About All Employees.         ");
        System.out.println(" 7- Deactivate & Activate Employee.     ");
        System.out.println(" 8- Attendance.                         ");
        System.out.println(" 9- Holiday.                           ");
        System.out.println(" 10- Exit                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                addEmployee();
                break;
            case 2:
                updateEmployee();
                break;
            case 3:
                deleteEmployee();
                break;
            case 4:
                searchEmployee();
                break;
            case 5:
                reportAboutEmployee();
                break;
            case 6:
                reportAllEmployee();
                break;
            case 7:
                Main.loop = true;
                while (Main.loop) {
                    deactivateAndActivate();
                }
                Main.loop = true;
                break;
            case 8:
                Main.loop = true;
                while (Main.loop) {
                    attendanceEmployee();
                }
                Main.loop = true;
                break;
            case 9:
                Main.loop = true;
                while (Main.loop) {
                    Holiday();
                }
                Main.loop = true;
                break;
            case 10:
                Main.loop = false;
                break;
            default:
                Main.invalidInput();
                break;
        }

    }

    public void addEmployee() {
        empType = -1;
        empStatus = -1;
        System.out.println("<<<<(:        | Add Employee |         :)>>>>");
        System.out.print(" Enter ID: ");
        empId = Main.s.nextLine();
        while (filesAndHelpers.isIdFound(empId)) {
            System.out.print(" This ID is taken try anthor one: ");
            empId = Main.s.nextLine();
        }
        System.out.print(" Enter Name: ");
        empName = Main.s.nextLine();
        System.out.print(" Enter Password: ");
        empPassword = Main.s.nextLine();
        System.out.print(" Enter Email: ");
        empEmail = Main.s.nextLine();
        System.out.print(" Enter a phone number: ");
        empPhoneNumber = Main.s.nextLine();
        System.out.println(" Type of Employee (1-)>Full-Time or(2-)>Part-Time ");
        while (empType != 1 && empType != 2) {
            System.out.print(" Enter: ");
            try {
                empType = Main.s.nextInt();
            } catch (InputMismatchException e) {
                Main.s.nextLine();
            }
            if (empType != 1 && empType != 2) {
                Main.invalidInput();
            }
        }
        Main.s.nextLine();
        empStatus = -1;
        while (empStatus != 0 && empStatus != 1) {
            System.out.print(" Enter Employee Status: ");
            try {
                empStatus = Main.s.nextInt();
            } catch (InputMismatchException e) {

            }
            if (empStatus != 0 && empStatus != 1) {
                Main.invalidInput();
            }
            Main.s.nextLine();
        }
        switch (empStatus) {
            case 1:
                status = true;
                employeesList.add(new Employee(empId, empName, empPassword, empPhoneNumber, empEmail, status, empType));
                System.out.println("******************************************");
                System.out.println("*        Employee have been Added        *");
                System.out.println("******************************************");
                filesAndHelpers.write(employeeFile, employeesList);
                break;
            case 0:
                status = false;
                employeesList.add(new Employee(empId, empName, empPassword, empPhoneNumber, empEmail, status, empType));
                System.out.println("******************************************");
                System.out.println("*        Employee have been Added        *");
                System.out.println("******************************************");
                filesAndHelpers.write(employeeFile, employeesList);
                break;
            default:
                Main.invalidInput();
                break;
        }

    }

    public void updateEmployee() {
        found = false;
        System.out.println("<<<<(:        | Update Employee |         :)>>>>");
        System.out.print("* Enter ID: ");
        tempID = Main.s.nextLine();
        for (Employee employee : employeesList) {
            if (tempID.equals(employee.getId())) {
                System.out.print("* Enter a new password: ");
                employee.setPassword(Main.s.nextLine());
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("******************************************");
            System.out.println("*          Changed Successfully          *");
            System.out.println("******************************************");
        } else {
            System.out.println("******************************************");
            System.out.println("*          Employee NOT FOUND!!          *");
            System.out.println("******************************************");
        }

    }

    public void deleteEmployee() {
        tempID = null;
        found = false;
        System.out.println("<<<<(:        | Delete Employee |         :)>>>>");
        System.out.print("* Enter ID: ");
        tempID = Main.s.nextLine();
        for (Employee employee : employeesList) {
            if (tempID.equals(employee.getId())) {
                employeesList.remove(employee);
                found = true;
                break;
            }
        }
        if (found) {
            filesAndHelpers.write(employeeFile, employeesList);
            System.out.println("******************************************");
            System.out.println("*          Deleted Successfully          *");
            System.out.println("******************************************");
        } else {
            System.out.println("******************************************");
            System.out.println("*          Employee NOT FOUND!!          *");
            System.out.println("******************************************");
        }

    }

    public void searchEmployee() {
        tempID = null;
        found = false;
        System.out.println("<<<<(:        | Search Employee |         :)>>>>");
        System.out.print("* Enter ID: ");
        tempID = Main.s.nextLine();
        for (Employee employee : employeesList) {
            if (tempID.equals(employee.getId())) {
                str = employee.searchPerson();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("******************************************");
            System.out.println("*          Employee NOT FOUND!           *");
            System.out.println("******************************************");
        }

    }

    public void reportAboutEmployee() {
        System.out.println("<<<<(:        | Report about an Employee |         :)>>>>");
        tempID = null;
        found = false;
        System.out.print("Enter ID or Name: ");
        tempID = Main.s.nextLine();
        for (Employee employee : employeesList) {
            if (tempID.equals(employee.getId()) || tempID.equals(employee.getName())) {

                System.out.println("* " + employee + "  *");

                found = true;
            }
        }
        if (!found) {
            System.out.println("******************************************");
            System.out.println("*          Employee NOT FOUND!!          *");
            System.out.println("******************************************");
        }
    }

    
    public void reportAllEmployee() {
        if (employeesList.size() > 0) {
            for (Employee employee : employeesList) {
                System.out.println("* " + employee + "  *");
            }
        } else {
            System.out.println("******************************************");
            System.out.println("*           No Employees Found           *");
            System.out.println("******************************************");
        }

    }

    public void deactivateAndActivate() {
        Main.loop = true;
        System.out.println("<<<<(:        | Deactivate & Activate Employee |         :)>>>>");
        System.out.println(" 1- Activate.                           ");
        System.out.println(" 2- Deactivate.                         ");
        System.out.println(" 3- Exit.                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                System.out.println("<<<<(:        | Activate Employee |         :)>>>>");
                String tempID;
                boolean found = false;
                System.out.print(" Enter ID: ");
                tempID = Main.s.nextLine();
                for (Employee employee : employeesList) {
                    if (tempID.equals(employee.getId())) {
                        employee.setStatus(true);
                        filesAndHelpers.write(employeeFile, employeesList);
                        System.out.println("******************************************");
                        System.out.println("*    the account has been activated     *");
                        System.out.println("******************************************");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("******************************************");
                    System.out.println("*          Employee NOT FOUND!!          *");
                    System.out.println("******************************************");
                }

                break;
            case 2:
                System.out.println("<<<<(:        | Deactivate Employee |         :)>>>>");

                found = false;
                tempID = null;
                System.out.print(" Enter ID: ");
                tempID = Main.s.nextLine();
                for (Employee employee : employeesList) {
                    if (tempID.equals(employee.getId())) {
                        employee.setStatus(false);
                        filesAndHelpers.write(employeeFile, employeesList);
                        System.out.println("******************************************");
                        System.out.println("*     The account has been disabled      *");
                        System.out.println("******************************************");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("******************************************");
                    System.out.println("*          Employee NOT FOUND!!          *");
                    System.out.println("******************************************");
                }
                break;
            case 3:
                Main.loop = false;
                break;

            default:
                Main.invalidInput();
                break;
        }
    }

    public void attendanceEmployee() {
        Main.loop = true;
        System.out.println("<<<<(:        | Attendance Employee |         :)>>>>");
        System.out.println(" 1- Time of attendance.                 ");
        System.out.println(" 2- Time of departure.                 ");
        System.out.println(" 3- Exit.                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                System.out.println("<<<<(:        | Time of attendance |         :)>>>>");
                System.out.print(" Enter Time: ");
                super.setTimeOfAttendance(Main.s.nextLine());
                filesAndHelpers.write(Admin.managerFile, Admin.managersList);
                System.out.println("******************************************");
                System.out.println("*    Time of Attenddance has been set    *");
                System.out.println("******************************************");
                break;
            case 2:
                System.out.println("<<<<(:        | Time of departure |         :)>>>>");
                System.out.print(" Enter Time: ");
                setTimeOfDeparture(Main.s.nextLine());
                filesAndHelpers.write(Admin.managerFile, Admin.managersList);
                System.out.println("******************************************");
                System.out.println("*     Time of Departure has been set     *");
                System.out.println("******************************************");
                break;
            case 3:
                Main.loop = false;
                break;
            default:
                Main.invalidInput();
                break;
        }

    }


}
