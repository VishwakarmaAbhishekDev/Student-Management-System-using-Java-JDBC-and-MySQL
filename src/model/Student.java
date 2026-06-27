package model;

public class Student {
	
private int id;
private String name;
private int age;
private String course;
private int marks;


public Student(String name, int age, String course, int marks) {
	this.name = name;
	this.age = age;
	this.course = course;
	this.marks = marks;
}


public int getId() {
	return id;
}


public void setId(int id) {
	this.id = id;
}


public String getName() {	
	return name;
}


public void setName(String name) {
	this.name = name;
}


public int getAge() {
	return age;
}


public void setAge(int age) {
	this.age = age;
}


public String getCourse() {
	return course;
}


public void setCourse(String course) {
	this.course = course;
}


public int getMarks() {
	return marks;
}


public void setMarks(int marks) {
	this.marks = marks;
}



	

}
