package javaAssignments;
import java.util.*;
public class usingwhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
//		while(n<=100) {
//			System.out.println(n);
//			n++;
//		}
		do {
			System.out.println(n);
			n++;
		}
		while(n<=100);
		

	}

}
