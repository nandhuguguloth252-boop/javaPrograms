package com.javaPractice;
import java.util.*;
public class Day {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your day");
	String day=sc.nextLine();
	if(day=="Monday" || day=="Tuesday" || day=="wednesday" || day=="thursday" || day=="friday"  ) {
		System.out.println("Uff, It's a weekday");
		}
	else {
		System.out.println("Yayy, It's a weekend");
	    }
		
	}

}
