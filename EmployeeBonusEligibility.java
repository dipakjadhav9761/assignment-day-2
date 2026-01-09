package controlStatement;

import java.util.Scanner;

public class EmployeeBonusEligibility {
	public static void main(String[]args) {
		Scanner read=new Scanner(System.in);
		
		System.out.println("Enter Your Salary:");
		int salary=read.nextInt();
		
		System.out.println("Enter Your Experiance(year):");
		int Exp=read.nextInt();
		
		if(salary>=30000 && Exp>=3) {
			System.out.println("BONUS ELIGIBLE");
		}
		
		
	}

}
