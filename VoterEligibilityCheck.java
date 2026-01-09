package controlStatement;

import java.util.Scanner;

public class VoterEligibilityCheck {
	public static void main(String[]args) {
		Scanner read=new Scanner(System.in);
		System.out.println("Enter Person Age:");
		int age=read.nextInt();
		
		if(age>=18) {
			System.out.println("ELIGIBLE TO VOTE");
		}
		else {
			System.out.println("NOT ELIGIBLE");
			
		}

	}

}
