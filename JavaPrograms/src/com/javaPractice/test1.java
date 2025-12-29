package com.javaPractice;
import java.util.*;
public class test1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//System.out.println("What is your online assessement?");
		String examstatus="Pass";

		if(examstatus == "Pass") {
			System.out.println("Please wait for the further rounds");
			String round1status="Pass";
			if(round1status=="Pass") {
				System.out.println("you have cleared round 1 interview, please wait for round 2");
				String round2status="Pass";
				if(round2status=="Pass") {
					System.out.println("you have cleared round 2 interview, please wait for HR round ");
					}
				else {
					System.out.println("You can go to home");
				}
			}
			else {
				System.out.println("You can go to home");
			}
		}
		else {
			System.out.println("You can go to home");
		}
			
}}