package dsa.com;

import java.util.Scanner;

public class DetailsDemo {

	public static void main(String[] args) {
		 
		 Scanner sc=new Scanner(System.in);
		 
		 System.out.print("Enter number of students: ");
	        int n = sc.nextInt();
	        sc.nextLine();  

	         
	        PersonDetails[] pd = new PersonDetails[n];

	        
	        for (int i = 0; i < n; i++) {
	            System.out.println("\nEnter details for Student " + (i + 1));
	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter Phone number: ");
	            long phno = sc.nextLong();
	            System.out.print("Enter age: ");
	            int age = sc.nextInt();
	            sc.nextLine();  
	            pd[i] = new  PersonDetails(name, phno, age);
	        }

	         
	        System.out.println("\n===== Student Details =====");
	        for (PersonDetails s : pd) {
	            s.personInf();
	            System.out.println("----------------------------");
	        }

	        sc.close();
	 
		 
	}

}
