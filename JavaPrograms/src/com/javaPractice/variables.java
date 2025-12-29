package com.javaPractice;

public class variables {
	//Datatype variable_name = data;
	int firstNumber=1;             //Instance variables or Non-Static variable
	static int secondNumber =2;    //class variables   or Static variable
	public static void main(String[] args) {
	
		float MATH_PI=3.14f;       //Local variables
		int number=123;
		String name ="nancy";
		String NAME ="nandhu";
	//$,_ used in variable name
		variables v= new variables();
		System.out.println(v.firstNumber);
		System.out.println(secondNumber);
		System.out.println(MATH_PI);
		System.out.println(number);
		System.out.println(name);
		System.out.println(NAME);
		
	}

}
