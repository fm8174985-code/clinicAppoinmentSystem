package clinicmodel;

public class Doctor extends Person {
	private String specialization;
	private double consultationFee;
	
public Doctor(String id, String name,String phone,String specialization,double consultationFee) {
	super(id,name,phone);
	this.specialization=specialization;
	this.consultationFee=consultationFee;
}
public String getspecialization() {	
	return specialization;
}
public void setspecialization(String specialization) {
	this.specialization=specialization;
}
public double getconsultationFee() {
	return consultationFee;
}
public void setconsultationFee(double consultationFee) {
	this.consultationFee=consultationFee;
}
public  void displayroleDetails() {
	System.out.println("Doctor id:" +getid());
	System.out.println("name:" +getname());
	System.out.println("phone :" +getphone());
	System.out.println("specialization" +getspecialization());
	System.out.println("consultationFee:" +getconsultationFee());
	
	
}
}
