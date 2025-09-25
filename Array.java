package dsa.com;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a Number of Student :");
		 int n=sc.nextInt();
		
		 int[] marks=new int[n];
		 
		 for(int i=0;i<n;i++ ) {
			System.out.println("Enter marks of student "+(i+1)+ " :");
			marks[i]=sc.nextInt();
		 }
		 
		 System.out.println("-----Student marks details-------");
		 for(int i=0;i<n;i++) {
			 System.out.println("Student "+(i+1)+" : "+marks[i]);
		 }
		 
		 sc.close();
		 }
	}


