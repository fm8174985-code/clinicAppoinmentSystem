package clinicmodel;

public class Appoinment {
	private String appoinmentid;
	private String date;
	private String status;
	
public Appoinment(String appoinmentid,String date,String status) {
	this.date=date;
	this.appoinmentid=appoinmentid;
	this.status=status;
}
public String getappoinmentid (){
	return appoinmentid;
}
 public void setappoinmentid( String appoinmentid ) {
	 this.appoinmentid=appoinmentid;
 }
 public String getdate (){
		return date;		
}
 public void setdate( String date ) {
	 this.date=date;
	 }
 public String getstatus (){
		return status;
 }
 public void setstatus( String status ) {
	 this.status=status;
 }
 public  void displayAppoinmentDetails() {
 	System.out.println("appoinmentid:" +getappoinmentid());
 	System.out.println("date:" +getdate());
 	System.out.println("status :" +getstatus());
 	
 }
 
}