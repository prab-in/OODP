package com.student;
import java.util.ArrayList;
public class Management {
	static ArrayList<String> students = new ArrayList();
	public static void main(String[] args) {
		System.out.println("Welcome to Student Details");
		System.out.println("..........................");
		addStudent("Aadesh");
		addStudent("Gopal");
		addStudent("Nihit");
		
//		displayInfo();
	}
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name+" added successfully");
	}
	public static void displayInfo() {
		System.out.println("Student---------Lists:");
		for(String student:students) {
			System.out.println(student);
		}
		
	}
}
