package College_Project;

import java.io.*;

/*
 * Design Pattern: Singleton (HW3).
 * Problem solved: several parts of the program could create separate DataManager
 * instances that read/write the same file, with no single point of control over
 * persistence. Now there is exactly one instance, accessed globally through
 * getInstance(), so the whole system saves and loads through the same object.
 */
public class DataManager {
    private static final String FILE_NAME = "data.ser";

    private static DataManager instance;

    private DataManager() {
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public void save(College college) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(college);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public College load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (College) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting new.");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Saved data is not compatible with the current version. Starting new.");
            return null;
        }
    }
}
