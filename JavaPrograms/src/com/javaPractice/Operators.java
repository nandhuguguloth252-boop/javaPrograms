package com.javaPractice;

public class Operators {

	public static void main(String[] args) {
		int a=20;
		int b=10;
		/*
		 * Arithmatic Operators 
		 * Binary
		 * +,-,*,/,%
		 */
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		//Unary
		//Increment ++
		//Decrement --
		
		System.out.println(a++);  //20   -21
		System.out.println(++a);  //22
		System.out.println(--a);  //21
		System.out.println(a--);  //21    -20
		System.out.println(b++);  //10    11
		System.out.println(b--);  //11     10
		System.out.println(b--);  //10      9
		System.out.println(--b);  //8
		System.out.println(++b);  //9
		System.out.println(++a);  //21
		
		//Relational 
		//==,<,>,<=,>=,!=
		
		System.out.println(a==b);
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a!=b);
		
		//Logical 
		//&&,||,!
		
		System.out.println(a>b && b<a);
		System.out.println(b>a || a<b);
		System.out.println(a<b || a>b);
		
		//Assingment 
		//=,+=,-=,*=,/=,%=
		
		System.out.println(a==b);
		System.out.println(a+=b);
		System.out.println(a-=b);
		System.out.println(a*=b);
		System.out.println(a/=b);
		System.out.println(a%=b);
		
		//Bitwise
		//&,|,^,<<,>>,>>>
		
		System.out.println(a&b);
		System.out.println(a|b);
		System.out.println(a^b);
		System.out.println(a<<b);
		System.out.println(a>>b);
		System.out.println(a>>>b);
		
		//Ternary
		// Conditon ? Expression1 :Expression2
		
		int x=10;
		String result;
		result=(x%2==0?"even":"odd");
		System.out.println(result);
		
		
	}

}
