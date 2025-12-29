package com.javaPractice;
import java.util.*;
public class userInput {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("What is your name?");
		String name=scanner.nextLine();
		
		//System.out.println("Hey! %s,How are you?\n",name);
		
		System.out.println("Hey!"+ name +",How are you?");
		String status=scanner.nextLine();
		
		
		System.out.println("What is your age?");
		int age=scanner.nextInt();
		
		System.out.println("Thankyou for your information");
		

	}

}
