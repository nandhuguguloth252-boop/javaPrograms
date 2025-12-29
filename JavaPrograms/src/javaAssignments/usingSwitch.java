package javaAssignments;
import java.util.*;
public class usingSwitch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Day:");
		String day=sc.nextLine();
		
		switch(day) {
		case "Monday":
		case "tuesday":
		case "wednesday":
		case "thursday":
		case "friday":
			System.out.println("Uff,It's a weekday");
			break;
		case "saturday":
		case "sunday":
			System.out.println("Yayy, It's a weekend");
			break;
			default :
				System.out.println("Invalid Day");
			
		
			
		}

	}

}
