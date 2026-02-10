
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Admin implements Serializable {

    static ArrayList<Manager> managersList = new ArrayList<Manager>();
    static ArrayList<HolidayRequest> HolidayReqsList = new ArrayList<HolidayRequest>();
    static File managerFile = new File("Managers.txt");
    static File holidaysFile = new File("Holidays.txt");
    ArrayList<HolidayRequest> tempLed = new ArrayList<HolidayRequest>();

    //  Code Smell resolved: Variables renamed to meaningful names
    String managerId, managerName, managerPassword, managerEmail, managerPhoneNumber;
    String temporaryInput; // بدل temp
    String searchManagerId; // بدل tempID



    int stat = -1, i, ind;
    boolean status, found, correct, mangFound, ok = false;

    Admin() {
        filesAndHelpers.readList(managerFile);
    }

    public void adminInterfaces() {
        Main.loop = true;
        System.out.println("<<<<(:         |  Admin |         :)>>>>");
        System.out.println(" 1- Add Manager.                         ");
        System.out.println(" 2- Update Manager.                       ");
        System.out.println(" 3- Delete Manager.                      ");
        System.out.println(" 4- Search about Manager.                ");
        System.out.println(" 5- Report about Manager.                ");
        System.out.println(" 6- Report All Managers.                 ");
        System.out.println(" 7- Holiday request.                     ");
        System.out.println(" 8- Deactivate & Activate Manager.       ");
        System.out.println(" 9- Get Manager count and Employee count.");
        System.out.println(" 10- Exit                                ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                addManager();
                break;
            case 2:
                updateManager();
                break;
            case 3:
                deleteManager();
                break;
            case 4:
                searchAboutManager();
                break;
            case 5:
                reportAboutManager();
                break;
            case 6:
                reportAllManagers();
                break;
            case 7:
                Main.loop = true;
                while (Main.loop) {
                    holidayRequest();
                }
                Main.loop = true;
                break;
            case 8:
                Main.loop = true;
                while (Main.loop) {
                    deactivateAndActivate();
                }
                Main.loop = true;
                break;
            case 9:
                System.out.println("<<<<(:    | Get Manager count and Employee count |  :)>>>>");
                System.out.println(" - Managers Count: " + managersList.size() + "                        ");
                System.out.println(" - Employees Count: " + Manager.employeesList.size() + "                  ");
                break;
            case 10:
                Main.loop = false;
                break;

            default:
                Main.invalidInput();
                break;
        }
    }

    public void addManager() {
        System.out.println("<<<<(:         | Add Manager |          :)>>>>");
        System.out.print(" Enter ID: ");
        managerId = Main.s.nextLine();
        while (filesAndHelpers.isIdFound(managerId)) {
            System.out.print("This ID is taken try anthor one: ");
            managerId = Main.s.nextLine();
        }
        System.out.print(" Enter Name: ");
        managerName = Main.s.nextLine();
        System.out.print(" Enter Password: ");
        managerPassword = Main.s.nextLine();
        System.out.print(" Enter E-mail: ");
        managerEmail = Main.s.nextLine();
        System.out.print(" Enter Phone Number: ");
        managerPhoneNumber = Main.s.nextLine();
        stat = -1;
        while (stat != 0 && stat != 1) {
            System.out.print(" Enter Manager Status: ");
            try {
                stat = Main.s.nextInt();
            } catch (InputMismatchException e) {
                // Code Smell: Replace Error Code with Exception -> silent catch, لا يعالج الخطأ
            }
            if (stat != 0 && stat != 1) {
                Main.invalidInput();
            }
            Main.s.nextLine();
        }

        switch (stat) {
            case 1:
                status = true;
                managersList.add(new Manager(managerId, managerName, managerPassword, managerEmail, managerPhoneNumber, status));
                filesAndHelpers.write(managerFile, managersList);
                System.out.println("******************************************");
                System.out.println("*       Manager Added Successfully       *");
                System.out.println("******************************************");
                break;
            case 0:
                status = false;
                managersList.add(new Manager(managerId, managerName, managerPassword, managerEmail, managerPhoneNumber, status));
                filesAndHelpers.write(managerFile, managersList);
                System.out.println("******************************************");
                System.out.println("*       Manager Added Successfully       *");
                System.out.println("******************************************");
                break;
            default:
                Main.invalidInput();
                break;
        }
    }

    public void updateManager() {
        System.out.println("<<<<(:         | Update Manager |          :)>>>>");
        System.out.print(" Enter ID: ");
        temporaryInput = Main.s.nextLine();
        for (Manager manager : managersList) {
            if (manager.getId().equals(temporaryInput)) {
                System.out.print(" Enter new Password: ");
                manager.setPassword(Main.s.nextLine());
                ok = true;
                break;
            }
        }
        if (ok) {
            filesAndHelpers.write(managerFile, managersList);
            System.out.println("******************************************");
            System.out.println("*       Password have been updated       *");
            System.out.println("******************************************");
            ok = false;
        } else {
            System.out.println("******************************************");
            System.out.println("*           Manager NOT FOUND!!          *");
            System.out.println("******************************************");
        }

    }


    public void deleteManager() {
        System.out.println("<<<<(:         | Delete Manager |          :)>>>>");
        temporaryInput = null;
        System.out.print(" Enter ID: ");
        temporaryInput = Main.s.nextLine();
        for (Manager manager : managersList) {
            if (manager.getId().equals(temporaryInput)) {
                managersList.remove(manager);
                ok = true;
                filesAndHelpers.write(managerFile, managersList);
                break;
            }
        }
        if (ok) {
            System.out.println("******************************************");
            System.out.println("*             Manager Deleted            *");
            System.out.println("******************************************");
            ok = false;
        } else {
            System.out.println("******************************************");
            System.out.println("           Manager NOT FOUND!!           *");
            System.out.println("******************************************");
        }

    }

    public void searchAboutManager() {
        System.out.println("<<<<(:         | Search About Manager |          :)>>>>");
        String temp;
        System.out.print(" Enter ID: ");
        temp = Main.s.nextLine();
        for (Manager manager : managersList) {
            if (manager.getId().equals(temp)) {
                System.out.println(" " + manager.searchPerson() + "    ");
                ok = true;
                break;
            }
        }
        if (ok) {
            ok = false;
        } else {
            System.out.println("******************************************");
            System.out.println("*           Manager NOT FOUND!!          *");
            System.out.println("******************************************");
        }

    }

    public void reportAboutManager() {
        System.out.println("<<<<(:         | Reort About Manager |          :)>>>>");
        String temp;
        System.out.print(" Enter ID or Name: ");
        temp = Main.s.nextLine();
        for (Manager manager : managersList) {
            if (manager.getId().equals(temp) || manager.getName().equals(temp)) {
                System.out.println("* " + manager + "  *");
                ok = true;
            }
        }
        if (ok) {
            ok = false;
        } else {
            System.out.println("******************************************");
            System.out.println("*          Manager NOT FOUND!!           *");
            System.out.println("******************************************");
        }

    }

    public void reportAllManagers() {
        System.out.println("<<<<(:         | Reort About All Manager |          :)>>>>");
        if (managersList.size() > 0) {
            for (Manager manager : managersList) {
                System.out.println("* " + manager + "  *");
            }
        } else {
            System.out.println("******************************************");
            System.out.println("*          No Managers FOUND!!           *");
            System.out.println("******************************************");
        }

    }

    public void holidayRequest() {
        Main.loop = true;
        System.out.println("<<<<(:        | Holiday Requests |         :)>>>>");
        System.out.println(" 1- View Holiday requests.              ");
        System.out.println(" 2- Accept the holiday.                 ");
        System.out.println(" 3- Reject the holiday.                 ");
        System.out.println(" 4- Exit                                ");
        System.out.print(" Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                viewRequests();
                break;
            case 2:
                acceptHoliday();
                break;
            case 3:
                rejectHoliday();
                break;
            case 4:
                Main.loop = false;
                break;
            default:
                Main.invalidInput();
                break;
        }
    }

    public void viewRequests() {

        if (HolidayReqsList.size() > 0) {
            for (HolidayRequest holidayReq : HolidayReqsList) {
                System.out.println("* " + holidayReq + "  *");

            }

        } else {
            System.out.println("******************************************");
            System.out.println("*       No Holiday Requests Found        *");
            System.out.println("******************************************");
        }
    }

    public void acceptHoliday() {
        System.out.println("<<<<(:        | Accept Holiday |         :)>>>>");
        if (HolidayReqsList.size() > 0) {
            tempLed = new ArrayList<HolidayRequest>();
            i = 0;
            ind = -1;
            found = false;
            correct = false;
            System.out.print(" Enter ID: ");
            searchManagerId = Main.s.nextLine();
            for (HolidayRequest holidayReq : HolidayReqsList) {
                if (holidayReq.getId().equals(searchManagerId) && holidayReq.getCheck() == -1) {
                    System.out.println();
                    System.out.println((i + 1) + ": " + holidayReq);
                    i++;
                    tempLed.add(holidayReq);
                    found = true;
                }
            }
            if (found) {
                while (!correct) {
                    System.out.print(" Requist Number: ");
                    try {
                        ind = Main.s.nextInt();
                    } catch (InputMismatchException e) {
                        ind = -1;
                    }
                    Main.s.nextLine();
                    if (ind - 1 < 0 && ind - 1 > tempLed.size() - 1) {
                        System.out.println("******************************************");
                        System.out.println("*           Requsit not found            *");
                        System.out.println("******************************************");

                    } else {
                        correct = true;
                    }
                }
                tempLed.get(ind - 1).setCheck(1);
                filesAndHelpers.find(searchManagerId);
                filesAndHelpers.write(managerFile, managersList);
                filesAndHelpers.write(holidaysFile, HolidayReqsList);
                System.out.println("******************************************");
                System.out.println("*           Requests Accepted            *");
                System.out.println("******************************************");
            } else {
                System.out.println("******************************************");
                System.out.println("* This person has no Holiday Requests    *");
                System.out.println("******************************************");
            }

        } else {
            System.out.println("******************************************");
            System.out.println("*       No Holiday Requests Found        *");
            System.out.println("******************************************");
        }
    }

    public void rejectHoliday() {
        System.out.println("<<<<(:        | Reject Holiday |         :)>>>>");
        if (HolidayReqsList.size() > 0) {
            tempLed = new ArrayList<HolidayRequest>();
            String tempID;
            i = 0;
            ind = -1;
            found = false;
            correct = false;
            System.out.print(" Enter ID: ");
            tempID = Main.s.nextLine();
            for (HolidayRequest holidayReq : HolidayReqsList) {
                if (holidayReq.getId().equals(tempID) && holidayReq.getCheck() == -1) {
                    System.out.println((i + 1) + ": " + holidayReq);
                    i++;
                    tempLed.add(holidayReq);
                    found = true;
                }
            }
            if (found) {
                ind = -1;
                while (!correct) {
                    System.out.print(" Requist Number: ");
                    try {
                        ind = Main.s.nextInt();
                    } catch (InputMismatchException e) {
                        ind = -1;
                    }

                    Main.s.nextLine();
                    if (ind - 1 < 0 && ind - 1 > tempLed.size() - 1) {
                        System.out.println("******************************************");
                        System.out.println("*           Requsit not found            *");
                        System.out.println("******************************************");

                    } else {
                        correct = true;
                    }
                }
                tempLed.get(ind - 1).setCheck(0);

                filesAndHelpers.find(tempID);
                filesAndHelpers.write(managerFile, managersList);
                filesAndHelpers.write(holidaysFile, HolidayReqsList);
                System.out.println("******************************************");
                System.out.println("*           Requests Rejected            *");
                System.out.println("******************************************");
            } else {
                System.out.println("******************************************");
                System.out.println("* This employee has no Holiday Requests  *");
                System.out.println("******************************************");
            }

        } else {
            System.out.println("******************************************");
            System.out.println("*       No Holiday Requests Found        *");
            System.out.println("******************************************");
        }
    }

    public void deactivateAndActivate() {
        Main.loop = true;
        System.out.println("<<<<(:        | Deactivate & Activate Managers |         :)>>>>");
        System.out.println(" 1- Activate.                           ");
        System.out.println(" 2- Deactivate.                         ");
        System.out.println(" 3- Exit.                               ");
        System.out.print("* Enter: ");
        Main.ScannerChoice();
        switch (Main.choice) {
            case 1:
                System.out.println("<<<<(:        | Activate Managers |         :)>>>>");
                searchManagerId = null;
                mangFound = false;
                System.out.print(" Enter ID: ");
                searchManagerId = Main.s.nextLine();
                for (Manager manager : managersList) {
                    if (searchManagerId.equals(manager.getId())) {
                        manager.setStatus(true);
                        filesAndHelpers.write(managerFile, managersList);
                        System.out.println("******************************************");
                        System.out.println("*     the account has been activated     *");
                        System.out.println("******************************************");
                        mangFound = true;
                        break;
                    }
                }
                if (!mangFound) {
                    System.out.println("******************************************");
                    System.out.println("*           Manager NOT FOUND!!          *");
                    System.out.println("******************************************");
                }
                break;
            case 2:
                System.out.println("<<<<(:        | Deactivate Managers |         :)>>>>");
                mangFound = false;
                searchManagerId = null;
                System.out.print(" Enter ID: ");
                searchManagerId = Main.s.nextLine();
                for (Manager manager : managersList) {
                    if (searchManagerId.equals(manager.getId())) {
                        manager.setStatus(false);
                        filesAndHelpers.write(managerFile, managersList);
                        System.out.println("******************************************");
                        System.out.println("*      The account has been disabled     *");
                        System.out.println("******************************************");
                        mangFound = true;
                        break;
                    }
                }
                if (!mangFound) {
                    System.out.println("******************************************");
                    System.out.println("*           Manager NOT FOUND!!          *");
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

 
}
