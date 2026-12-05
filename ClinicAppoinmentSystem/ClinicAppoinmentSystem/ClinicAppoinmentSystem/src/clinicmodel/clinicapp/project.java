package clinicapp;
import java.util.Scanner;
import clinicmodel.*;
import clinicservice.AppoinmentManager;
public class Main {
public static void main (String []args) {
	Scanner sc = new Scanner(System.in);
    AppoinmentManager manager = new AppoinmentManager();
    manager.loadFromFile();

    Person doc = new Doctor("D01", "Dr. Ahmed", "0300-1234567", "Cardiologist", 1500.0);
    Person pat = new Patient("P01", "Ali Raza", "0311-7654321", 25, "Fever");
    doc.displayroleDetails();
    pat.displayroleDetails();

    while (true) {
        System.out.println("n1.Add  2.View  3.Update  4.Delete  5.Search  6.Save & Exit");
        try {
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 1) {
                System.out.print("ID: "); String id = sc.nextLine();
                System.out.print("Date: "); String d = sc.nextLine();
                System.out.print("Status: "); String s = sc.nextLine();
                manager.addAppoinment(new Appoinment(id, d, s));
            } else if (ch == 2) {
                manager.viewAppoinments();
            } else if (ch == 3) {
                System.out.print("ID: "); String id = sc.nextLine();
                System.out.print("New Status: "); String s = sc.nextLine();
                manager.updateAppoinment(id, s);
            } else if (ch == 4) {
                System.out.print("ID: "); String id = sc.nextLine();
                manager.deleteAppoinment(id);
            } else if (ch == 5) {
                System.out.print("ID: "); String id = sc.nextLine();
                manager.searchAppoinment(id);
            } else if (ch == 6) {
                manager.saveToFile();
                sc.close();
                return;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

}

