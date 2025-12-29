package com.javaPractice;
import java.util.*;
public class StudentResult {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter your marks");
		int marks=sc.nextInt();
		
		if(marks<35) {
			System.out.println("Student is fail");
		}
		else if(marks==35) {
			System.out.println("Student is pass");
		}
		else if(marks>=35 && marks<=70) {
			System.out.println("Student secured Third class");
		}
		else if(marks>=70 && marks<=85) {
			System.out.println("Student secured second class");
		}
		else if(marks>85) {
			System.out.println("Student secured first class");
		}
		else {
			System.out.println("default value");
		}
		

	}

}
