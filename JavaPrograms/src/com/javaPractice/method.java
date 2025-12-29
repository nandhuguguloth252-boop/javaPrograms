package com.javaPractice;

public class method {
	static int currentBalance =1000;
	public void status() {
		System.out.println("Hello, Welcome to the banking application");
		System.out.println("Current Balance is :"+ currentBalance);
	}
	public void deposit(int amount){
		currentBalance+=amount;
		System.out.println("Current Balance is :"+ currentBalance);
		System.out.println("Amount is deposited successfully");
	}
	public void withdrawn(int amount){
		currentBalance-=amount;
		System.out.println("Current Balance is :"+ currentBalance);
		System.out.println("Amount is withdrawn successfully");
	}
	public static void main(String[] args){
		method m=new method();
		m.status();
		m.deposit(500);
		m.withdrawn(300);

	}

}
