package controlStatement;

import java.util.Scanner;

public class MinimumBalanceCheck {
	public static void main(String[]args) {
		Scanner read=new Scanner(System.in);
		System.out.println("Enter Your Balance:");
		double balance=read.nextDouble();
		
		if(balance>=1000) {
		System.out.println("Your Account Has BALANCE");
	}
	else {
		System.out.println("Your Account Has Low BALANCE");
	}

	}
}
