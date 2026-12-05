package clinicmodel;

public class Patient extends Person {
	private int age;
    private String issue;
    
    public Patient(String id, String name,String phone,int age,String issue) {
    	super(id,name,phone);
    	this.age=age;
    	this.issue=issue;
    }
    public int getage() {
    	return age;
    }
    public void setage(int age) {
    	this.age=age;
    }
    public String getissue() {
    	return issue;
    }
    public void setissue(String issue) {
    	this.issue=issue;
    }
    public  void displayroleDetails() {
    	System.out.println("Patient id:" +getid());
    	System.out.println("name:" +getname());
    	System.out.println("phone :" +getphone());
    	System.out.println("age :" +getage());
    	System.out.println("issue :" +getissue());
    	
}
}