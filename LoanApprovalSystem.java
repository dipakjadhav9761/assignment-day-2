package controlStatement;

import java.util.Scanner;

public class LoanApprovalSystem {
	public static void main(String[]args) {
		Scanner read=new Scanner(System.in);
//		input from the user
		System.out.println("Enter Age:");
		int age=read.nextInt();
		
		System.out.println("Enter Salary:");
		float salary=read.nextFloat();
		
		System.out.println("Credit Score:");
		int credit=read.nextInt();
		
//		if else
		if(age>=23) {
			if(salary>=25000 && credit>=700) {
				System.out.println("LOAN APPROVED");
			}
			else {
				System.out.println("LOAN REJECTED");
			}
		}
		
	}

}
