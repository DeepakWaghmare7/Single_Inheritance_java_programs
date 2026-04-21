package com.single_inheritance;

public class Student extends Person {

	int rollno;
	
	Student(String name,int rollno){
		super(name);
		this.rollno = rollno;
	}
	
	void displayrollno() {
		System.out.println("Roll No:" + rollno );
	}

}
