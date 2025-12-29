package com.javaPractice;

public class creatingObject {
	int i;
	int j;

	public creatingObject(){
	     i=10;
		 j=20;
	}
	
public creatingObject(int i,int j) {
	this.i=i;
	this.j=j;
	
}
	public static void main(String[] args) {
		creatingObject object1=new creatingObject(12,10);
		creatingObject object2=new creatingObject(10,45);
		creatingObject object3=new creatingObject();
		creatingObject object4=new creatingObject();
		
		System.out.println( object1.i);
		System.out.println( object2.j);
		System.out.println( object3.i);
		System.out.println( object4.j);

	}

}
