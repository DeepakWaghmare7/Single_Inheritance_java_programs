package com.single_inheritance;

public class Person {
	String name;
	
	Person(String name){
		this.name = name;
	}
	
	void displayname() {
		System.out.println("Name:" + name);
	}

}
