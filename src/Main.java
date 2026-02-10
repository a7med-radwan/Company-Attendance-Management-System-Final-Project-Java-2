
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner s = new Scanner(System.in);
    static String[] firstAdminArray = new String[3];
    static boolean loop = true, in = false;
    static File adminFile = new File("Admin.txt");
    static int choice;
    static Manager createAManager;
    static Employee createAnEmployee;
    static Admin createAnAdmin;
    static ObjectOutputStream oos;
    static ObjectInputStream ois;
    static PrintWriter writer;

    public static void invalidInput() {
        System.out.println("************************************");
        System.out.println("*           Invalid Input          *");
        System.out.println("************************************");
    }

    public static void ScannerChoice() {
        try {
            choice = s.nextInt();
        } catch (InputMismatchException a) {
            choice = -1;
        }
        s.nextLine();
    }

    public static void main(String[] args) throws IOException {
        if (!adminFile.exists()) {
            adminFile.createNewFile();
        }
        if (!Admin.managerFile.exists()) {
            Admin.managerFile.createNewFile();
        }
        if (!Manager.employeeFile.exists()) {
            Manager.employeeFile.createNewFile();
        }
        if (!Admin.holidaysFile.exists()) {
            Admin.holidaysFile.createNewFile();
        }
        Admin.managersList = filesAndHelpers.readList(Admin.managerFile);
        Admin.HolidayReqsList = filesAndHelpers.readList(Admin.holidaysFile);
        try {
            Scanner in = new Scanner(adminFile);
            if (!in.hasNext()) {
                System.out.println("<<<<(:    | New Admin |    :)>>>>");
                System.out.print("Enter ID: ");
                firstAdminArray[0] = s.nextLine();
                System.out.print("Enter Username: ");
                firstAdminArray[1] = s.nextLine();
                System.out.print("Enter Password: ");
                firstAdminArray[2] = s.nextLine();
                try {
                    writer = new PrintWriter(adminFile);
                    writer.print(firstAdminArray[0] + " " + firstAdminArray[1] + " " + firstAdminArray[2]);
                    writer.close();
                } catch (FileNotFoundException e) {
                }
            } else {
                firstAdminArray = in.nextLine().split(" ");
                in.close();
            }
        } catch (FileNotFoundException e) {
        }
        while (loop) {
            loginScreen();
        }

    }

    public static void loginScreen() {
        loop = true;
        System.out.println("<<<<(:      | Login Screen |      :)>>>>");
        System.out.println(" 1- Login as Admin.                      ");
        System.out.println(" 2- Login as Manager.                    ");
        System.out.println(" 3- Login as Employee.                   ");
        System.out.println(" 4- About System.                        ");
        System.out.println(" 5- Exit                                 ");
        System.out.print(" Enter:");
        ScannerChoice();
        switch (choice) {
            case 1:
                LoginPerson.adminLogin();
                break;
            case 2:
                LoginPerson.managerLogin();
                break;
            case 3:
                LoginPerson.employeeLogin();
                break;
            case 4:
                LoginPerson.systemInformation();
                break;
            case 5:
                loop = false;
                break;
            default:
                invalidInput();
                break;
        }
    }

}
