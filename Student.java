package com.codegnan.oopexamples;

import java.util.Scanner;

public class Student {
	int rollnumber;
	String name;

	public Student(int rollnumber, String name) {
		super();
		this.rollnumber = rollnumber;
		this.name = name;
	}

	public void display() {
		System.out.println(" RollNumber : " + rollnumber);
		System.out.println("Name :" + name);
	}

	// from end user
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int rollNumber = scanner.nextInt();
		String name = scanner.next();
		Student s1 = new Student(rollNumber, name);
		s1.display();
		scanner.close();
	}

}
