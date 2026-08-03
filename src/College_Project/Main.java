package College_Project;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        CollegeFacade facade = new CollegeFacade();

        if (facade.loadCollege()) {
            System.out.println("System loaded from saved data.");
        } else {
            System.out.println("Enter college name:");
            facade.createCollege(scan.nextLine());
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> facade.saveCollege()));

        CollegeUI ui = new CollegeUI(facade, scan);
        ui.run();

        scan.close();
    }
}
