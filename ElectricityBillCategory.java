package controlStatement;

import java.util.Scanner;

public class ElectricityBillCategory {
	public static void main(String[]args) {
		Scanner read=new Scanner(System.in);
		System.out.println("Enter Your Units");
		int unit=read.nextInt();
		
		if(unit>100) {
			if(unit>100 && unit<=300) {
				System.out.println("MEDIUM USAGE");
			}
			else {
				System.out.println("HIGH USAGE");
			}
		}
			else {
				System.out.println("LOW USAGE");
				
			}
			
		}
	
	}

