package dsa.com;

import java.util.Scanner;

public class Arraynum {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 
		 long[] mobno=new long[5];
		  
		 for(long i=0;i<5;i++) {
		 System.out.println("Enter a number "+(i+1)+" : ");
			 mobno[ (int) i]=sc.nextLong();
		 }
		 System.out.println("------------Total numbers----------");
		 for(long i=0;i<5;i++) {
			 System.out.println("Phone Number"+(i+1)+" : "+mobno[(int) i]);
		 }
	}

}
