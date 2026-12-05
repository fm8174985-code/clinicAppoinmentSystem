package clinicapp;
import java.util.Scanner;
import clinicmodel.*;
import clinicservice.AppoinmentManager;
public class Main {
public static void main (String []args) {
	Scanner sc = new Scanner(System.in);
    AppoinmentManager manager = new AppoinmentManager();
    manager.loadFromFile();

    Person doc = new Doctor("D01", "Dr. Hamid", "03173942945", "Cardiologist", 4500.0);
    Person pat = new Patient("P01", "Mir Rashid", "0311-7654321", 2015, "Fever");
    doc.displayroleDetails();
    pat.displayroleDetails();

    while (true) {
        System.out.println("n1.Add  2.View  3.Update    4.Save");
        try {
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 1) {
                System.out.print("ID: "); String id =sc.nextLine();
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
            	manager.saveToFile();
                System.out.print("Appoinment saved successfully "); String id = sc.nextLine();
               
        
            
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

}

