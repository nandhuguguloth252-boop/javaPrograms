package javaAssignments;

import java.util.Scanner;

public class ArithmeticOperation_switch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number:");
		int number=sc.nextInt();
		
		System.out.println("Enter the second number:");
		int number1=sc.nextInt();
		
		System.out.println("Enter the target operation:");
         char symbol=sc.next().charAt(0);
		 
         switch(symbol) {
         case '+':
        	 System.out.println(number+number1);
        	 break;
         case '-':
        	 System.out.println(number-number1);
        	 break;
         case '*':
        	 System.out.println(number*number1);
        	 break;
         case '/':
        	 System.out.println(number/number1);
        	 break;
         case '%':
        	 System.out.println(number%number1);
        	 break;
        	 default:
        		 System.out.println("Invalid symbol");
        		 
        	 
         }
		

	}

	

}
