package clinicservice; 
import java.io.*;
import java.util.LinkedList;
import clinicmodel.Appoinment;

public class AppoinmentManager implements Manageable {
	LinkedList<Appoinment> list = new LinkedList<>();

    public void addAppoinment(Appoinment app) {
    	if (app.getappoinmentid().trim().isEmpty()) throw new IllegalArgumentException("ID is empty!");
    	list.add(app);
    }

    public void viewAppoinments1() {
        for (Appoinment a : list) a.displayAppoinmentDetails();
    }

    public void updateAppoinment(String id, String status) {
    	for (Appoinment a : list) if (a.getappoinmentid().equalsIgnoreCase(id)) a.setstatus(status);
    }

    public void saveAppoinment(String id) {
        list.removeIf(a -> a.getappoinmentid().equalsIgnoreCase(id));
    }
    public void saveToFile() {
        try (PrintWriter w = new PrintWriter(new FileWriter("appointments.txt"))) {
            for (Appoinment a : list) w.println(a.getappoinmentid() + "," + a.getdate() + "," + a.getstatus());
        } catch (IOException e) { System.out.println(e.getMessage()); }
    }
    public void loadFromFile() {
        try (BufferedReader r = new BufferedReader(new FileReader("appointments.txt"))) {
            String line;
            while ((line = r.readLine()) != null) {
                int c1 = line.indexOf(","), c2 = line.indexOf(",", c1 + 1);
                list.add(new Appoinment(line.substring(0, c1), line.substring(c1 + 1, c2), line.substring(c2 + 1)));
            }
        } catch (Exception ignored) {}
    }

	public void viewAppoinments() {

		
	}

	public void deleteAppoinment(String id) {

		
	}


	public void searchAppoinment(String id) {
	
		
	}

}
