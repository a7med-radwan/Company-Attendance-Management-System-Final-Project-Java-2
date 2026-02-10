
public class LoginPerson {

    public static void adminLogin() {
        Manager.employeesList = filesAndHelpers.readList(Manager.employeeFile);
        String[] tempArray = new String[2];
        while (!Main.in) {
            System.out.println(" <<<<(:     | Login as Admin |    :)>>>>");
            System.out.print(" Admin Username: ");
            tempArray[0] = Main.s.nextLine();
            System.out.print(" Admin Password: ");
            tempArray[1] = Main.s.nextLine();
            if (tempArray[0].equals(Main.firstAdminArray[1]) && tempArray[1].equals(Main.firstAdminArray[2])) {
                Main.createAnAdmin = new Admin();
                Main.in = true;
            } else {
                System.out.println("************************************");
                System.out.println("*   !Wrong Username or Password!   *");
                System.out.println("************************************");
                break;

            }
        }
        Main.in = false;
        if (Main.createAnAdmin != null) {
            Main.loop = true;
            while (Main.loop) {
                Main.createAnAdmin.adminInterfaces();
            }
            Main.loop = true;
        }
    }

    public static void managerLogin() {
        Manager.employeesList = filesAndHelpers.readList(Manager.employeeFile);
        String[] tempArray = new String[2];
        while (!Main.in) {
            System.out.println("<<<<(:       | Login as Manager |      :)>>>>");
            System.out.print(" Manager Username: ");
            tempArray[0] = Main.s.nextLine();
            System.out.print(" Manager Password: ");
            tempArray[1] = Main.s.nextLine();
            for (Manager manager : Admin.managersList) {
                if (tempArray[0].equals(manager.getName()) && tempArray[1].equals(manager.getPassword())) {
                    Main.createAManager = manager;
                    Main.in = true;
                    break;
                }
            }
            if (Main.createAManager != null) {
                System.out.println(Main.createAManager.getStatus());
                if (Main.createAManager.getStatus()) {
                    Main.loop = true;
                    while (Main.loop) {
                        Main.createAManager.managerInterFace();
                    }
                    Main.loop = true;
                } else {
                    System.out.println("***********************************");
                    System.out.println("*   ! The Account is disabled !   *");
                    System.out.println("***********************************");
                    break;
                }

            } else {
                System.out.println("************************************");
                System.out.println("*   !Wrong Username or Password!   *");
                System.out.println("************************************");
                break;

            }
        }
        Main.in = false;

    }

    public static void employeeLogin() {
        Manager.employeesList = filesAndHelpers.readList(Manager.employeeFile);
        Main.loop = true;
        String[] tempArray ;
        tempArray = new String[2];
        filesAndHelpers.readList(Manager.employeeFile);
        while (!Main.in) {
            System.out.println("<<<<(:     | Login as Employee |      :)>>>>");
            System.out.print(" Employee Username: ");
            tempArray[0] = Main.s.nextLine();
            System.out.print(" Employee Password: ");
            tempArray[1] = Main.s.nextLine();
            for (Employee employee : Manager.employeesList) {
                if (tempArray[0].equals(employee.getName()) && tempArray[1].equals(employee.getPassword())) {
                    Main.createAnEmployee = employee;
                    Main.in = true;
                    break;
                }
            }
            if (Main.createAnEmployee != null) {
                if (Main.createAnEmployee.getStatus()) {
                    Main.loop = true;
                    while (Main.loop) {
                        Main.createAnEmployee.employeeInterface();
                    }
                    Main.loop = true;
                } else {
                    System.out.println("***********************************");
                    System.out.println("*   ! The Account is disabled !   *");
                    System.out.println("***********************************");
                    break;
                }

            } else {
                System.out.println("***********************************");
                System.out.println("*   !Wrong Username or Password!  *");
                System.out.println("***********************************");

                break;
            }
        }
        Main.in = false;

    }

    public static void systemInformation() {
        System.out.println("<<<<(:       | System Information |      :)>>>>");
        System.out.println(" -Copmany Management System               ");
        System.out.println(" -Developed by Ahmed && Ibrahim           ");
        System.out.println(" -ID ::120220252 && ID ::120221760            ");

    }
}
