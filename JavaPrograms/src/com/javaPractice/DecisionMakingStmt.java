package com.javaPractice;
import java.util.*;
public class DecisionMakingStmt {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter your number?");
		int number=sc.nextInt();
		
		if(number>0) 
			System.out.println("Positev number");
			
		if(number<0)
			System.out.println("Negative Number");
		
	}

}
