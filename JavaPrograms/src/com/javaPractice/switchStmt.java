package com.javaPractice;
import java.util.*;
public class switchStmt {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter your choice");
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("This is the first Statement");
			break;
		case 2:
			System.out.println("This is the second Statement");
			break;
		case 3:
			System.out.println("This is the third Statement");
			break;
		case 4:
			System.out.println("This is the fourth Statement");
			break;
		case 5:
			System.out.println("This is the fifth Statement");
			break;
			default:
				System.out.println("This is the default statement");
		}
		

	}

}
