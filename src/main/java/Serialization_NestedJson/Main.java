package Serialization_NestedJson;

import java.util.ArrayList;

public class Main {
private String course;
private String duration;
private String fees;
private Address address;
private ArrayList<Student> student;
private Trainer trainer;

public Trainer getTrainer() {
	return trainer;
}
public void setTrainer(Trainer trainer) {
	this.trainer = trainer;
}
public ArrayList<Student> getStudent() {
	return student;
}
public void setStudent(ArrayList<Student> student) {
	this.student = student;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}
public String getDuration() {
	return duration;
}
public void setDuration(String duration) {
	this.duration = duration;
}
public String getFees() {
	return fees;
}
public void setFees(String fees) {
	this.fees = fees;
}
public Address getAddress() {
	return address;
}
public void setAddress(Address address) {
	this.address = address;
}


	
}
