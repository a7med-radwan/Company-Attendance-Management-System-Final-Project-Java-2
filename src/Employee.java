
import java.io.Serializable;

public class Employee extends Person implements Serializable {

    String typeOfEmployee;
    boolean attend;

    Employee(String id, String Name, String Password, String phoneNumber, String email, boolean status, int typeOfEmployee) {
        super(id, Name, Password, phoneNumber, email, status);
        switch (typeOfEmployee) {
            case 1:
                this.typeOfEmployee = "Full-Time";
                break;
            case 2:
                this.typeOfEmployee = "Part-Time";

                break;
        }
    }

    public void employeeInterface() {
        Main.loop = true;
        System.out.println("<<<<(:        | Employee |         :)>>>>");
        System.out.println(" 1- Change Password.                    ");
        System.out.println(" 2- Attendance.                         ");
        System.out.println(" 3- Holiday.                            ");
        System.out.println(" 4- Exit.                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                changePassword();
                break;
            case 2:
                attend = true;
                while (attend) {
                    attendance();
                }
                Main.loop = true;

                break;
            case 3:
                Main.loop = true;
                while (Main.loop) {
                    Holiday();
                }
                Main.loop = true;
                break;
            case 4:
                Main.loop = false;
                break;
            default:
                Main.invalidInput();
                break;

        }
    }

    public void changePassword() {
        System.out.println("<<<<(:        | Change Password |         :)>>>>");
        System.out.print(" Enter new Password: ");
        this.setPassword(Main.s.nextLine());
        filesAndHelpers.write(Manager.employeeFile, Manager.employeesList);
        System.out.println("******************************************");
        System.out.println("*       Password changed succfully       *");
        System.out.println("******************************************");
    }

    public void attendance() {
        System.out.println("<<<<(:        | Attendance |         :)>>>>");
        System.out.println(" 1- Time of attendance.                 ");
        System.out.println(" 2- ATime of  departure.                ");
        System.out.println(" 3- Exit.                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                System.out.println("<<<<(:        |  Time of Attendance |         :)>>>>");
                System.out.print(" Enter Time: ");
                setTimeOfAttendance(Main.s.nextLine());
                filesAndHelpers.write(Manager.employeeFile, Manager.employeesList);
                System.out.println("******************************************");
                System.out.println("*    Time of Attenddance has been set    *");
                System.out.println("******************************************");
                break;
            case 2:
                System.out.println("<<<<(:        |  Time of departure |         :)>>>>");
                System.out.print(" Enter Time: ");
                setTimeOfDeparture(Main.s.nextLine());
                filesAndHelpers.write(Manager.employeeFile, Manager.employeesList);
                System.out.println("******************************************");
                System.out.println("*     Time of Departure has been set     *");
                System.out.println("******************************************");
                break;
            case 3:
                attend = false;
                break;
            default:
                Main.invalidInput();
                break;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " || Type of Employee: " + typeOfEmployee;
    }

}
