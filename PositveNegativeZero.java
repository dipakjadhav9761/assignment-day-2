package controlStatement;

import java.util.Scanner;

public class PositveNegativeZero {
	public static void main(String[] args) {
		Scanner read=new Scanner(System.in);
		
		System.out.println("Enter Your Number:");
		int num=read.nextInt();
		
		if(num>0) {
			System.out.println("Positive Number");
		}
		if(num<0) {
			System.out.println("Negative Number");
		}
		if(num==0) {
			System.out.println("Zero");
		}
	}

}
