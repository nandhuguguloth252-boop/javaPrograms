package com.javaPractice;
public class constructorsPractice {
       public int i=20;
			public static void main(String[] args) {
				constructorsPractice cp=new constructorsPractice(56);
				System.out.println(cp.i);
				}
			public constructorsPractice() {
				i=10;}
			public constructorsPractice(int a) {
			    i=a;}
			}



