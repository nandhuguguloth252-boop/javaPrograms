package com.javaPractice;
import java.util.*;
public class usingSwitch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int number=sc.nextInt();
		switch(number%2)
		{
		case 0:
			System.out.println("Even number");
			break;
		
		case 1 :
			System.out.println("Odd number");
			break;
		
		}
		}
		}
