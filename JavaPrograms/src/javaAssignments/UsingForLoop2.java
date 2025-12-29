package javaAssignments;

public class UsingForLoop2 {

	public static void main(String[] args) {
		// 200 to 25 odd numbers
//		for(int i=200;i>=25;i--) {
//			if(i%2!=0)
//				System.out.println(i);
//		}
		
		// 40 to 80 sum of even numbers
		/*
		 * int i,sum=0;
		 *  for( i=40;i<=80;i++) { 
		 *  if(i%2==0) sum+=i; }
		 * System.out.println(sum);
		 */
		
		// 50 to 150 prime numbers 
		int i;
		
		for( i=50;i<=150;i++) {
			int count=0;
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
				count++;
			    }
		       }
			if(count==2) {
				System.out.println(i);
		}
	}
  }
}

