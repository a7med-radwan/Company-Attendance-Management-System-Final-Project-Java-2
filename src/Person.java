
import java.io.Serializable;

public class Person implements Serializable {

    private String id;
    private String Name;
    private String Password;
    private String phoneNumber;
    private String email;
    private boolean status;
    private String timeOfAttendance, timeOfDeparture;
    String holId, holName, holReason, holDetails, holDate;
    boolean found;

    Person(String id, String Name, String Password, String phoneNumber, String email, boolean status) {
        this.id = id;
        this.Name = Name;
        this.Password = Password;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return Name;
    }

    public String getPassword() {
        return Password;
    }

    public boolean getStatus() {
        return status;
    }

    public String getStatus1() {
        return status ? "Active" : "Disabled";
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getTimeOfAttendance() {
        return timeOfAttendance;
    }

    public String getTimeOfDeparture() {
        return timeOfDeparture;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTimeOfAttendance(String timeOfAttendance) {
        this.timeOfAttendance = timeOfAttendance;
    }

    public void setTimeOfDeparture(String timeOfDeparture) {
        this.timeOfDeparture = timeOfDeparture;
    }

    public void Holiday() {
        Main.loop = true;
        System.out.println("<<<<(:        | Holiday |         :)>>>>");
        System.out.println(" 1- My Holidays.                        ");
        System.out.println(" 2- Creat Holiday.                      ");
        System.out.println(" 3- Exit.                               ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                displayHolidays();
                break;
            case 2:
                creatHolidays();
                break;
            case 3:
                Main.loop = false;
                break;
            default:
                Main.invalidInput();
                break;
        }

    }

    public void displayHolidays() {
        filesAndHelpers.readList(Admin.holidaysFile);
        found = false;
        System.out.println("<<<<(:       | My Holidays |       :)>>>>");
        for (HolidayRequest holidayReq : Admin.HolidayReqsList) {
            if (holidayReq.getId().equals(this.getId())) {
                found = true;
                System.out.println("* " + holidayReq + "  *");
            }

        }
        if (!found) {
            System.out.println("******************************************");
            System.out.println("*      You have no holiday requests      *");
            System.out.println("******************************************");
        }
    }

    public void creatHolidays() {
        
        System.out.println("<<<<(:         | Creat a holiday |        :)>>>>");
        System.out.println(" Enter Name: " + this.getName());
        holName = this.getName();
        System.out.print(" Enter a reason: ");
        holReason = Main.s.nextLine();
        System.out.print(" Enter details: ");
        holDetails = Main.s.nextLine();
        System.out.print(" Enter a date: ");
        holDate = Main.s.nextLine();
        Admin.HolidayReqsList.add(new HolidayRequest(this.getId(), holName, holReason, holDetails, holDate));
        filesAndHelpers.write(Admin.holidaysFile,Admin.HolidayReqsList );
        filesAndHelpers.write(Admin.managerFile, Admin.managersList);
        System.out.println("******************************************");
        System.out.println("*       Holiday Added Successfully       *");
        System.out.println("******************************************");
    }

    @Override
    public String toString() {
        return "ID:: " + id + " || Name:: " + Name + " || Password:: " + Password + " || Phone Number:: " + phoneNumber
                + " || Email: " + email + " || Status: " + (status ? "Active" : "Disabled") + " || Check in: "
                + (timeOfAttendance == null ? "Didn't check in" : timeOfAttendance) + " || Check out: "
                + (timeOfDeparture == null ? "Didn't check out" : timeOfDeparture);
    }

    public String searchPerson() {
        return "Nme:: " + this.Name + " || " + "Status:: " + (status ? "Active" : "Disabled");
    }
}
