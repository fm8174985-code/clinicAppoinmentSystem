package clinicmodel;

public abstract class Person {
	private String id;
	private String name;
	private String phone;

public Person(String id,String name, String phone) {
	this.id=id;
	this.name=name;
	this.phone=phone;
}
public String getid() {
	return id;
}
public void setid(String id) {
	this.id=id;
}
public String getname() {
	return name;
}
public void setname(String name) {
	this.name=name;
}
public String getphone() {
	return phone;
}
public void setphone(String phone) {
	this.phone=phone;
}
public abstract void displayroleDetails();
}
