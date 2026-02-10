
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class filesAndHelpers {

    public static void write(File filename, ArrayList data) {
        try {
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(data);
            oos.close();
        } catch (IOException e) {
        }
    }

    // Generic method to read any type of list from a file
    public static <T> ArrayList<T> readList(File filename) {
        ArrayList<T> list = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            list = (ArrayList<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public static boolean isIdFound(String id) {
        Admin.managersList = filesAndHelpers.readList(Admin.managerFile);
        Manager.employeesList = filesAndHelpers.readList(Manager.employeeFile);
        for (Manager manager : Admin.managersList) {
            if (manager.getId().equals(id)) {
                return true;
            }
        }
        for (Employee employee : Manager.employeesList) {
            if (employee.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static Person find(String id) {
        for (Manager manager : Admin.managersList) {
            if (manager.getId().equals(id)) {
                return manager;
            }
        }
        for (Employee employee : Manager.employeesList) {
            if (employee.getId().equals(id)) {
                return employee;
            }
        }
        // Using NoSuchElementException instead of returning null to indicate clearly
        throw new NoSuchElementException("Person with ID " + id + " not found.");
    }
}