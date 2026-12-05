package clinicservice;
import clinicmodel.Appoinment;
public interface Manageable {
void addAppoinment(Appoinment app);
void viewAppoinments();
void updateAppoinment(String id, String status);
void saveAppoinment(String id);


}
