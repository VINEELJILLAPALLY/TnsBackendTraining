package com.kprit.tns.backendtraining.basics;

import java.util.*;
public class Arithmetic {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter 1st value: ");
		int num1=sc.nextInt();
		System.out.print("Enter 2nd value: ");
		int num2=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter operation to be performed Add,Sub,Mul,Div,Mod: ");
		String opp=sc.nextLine();
		
		if(opp.equals("Add")) {
			System.out.print(num1+num2);
		}
		else if(opp.equals("Sub")) {
			System.out.print(num1-num2);
		}
		else if(opp.equals("Mul")) {
			System.out.print(num1*num2);
		}
		else if(opp.equals("Div")) {
			System.out.print(num1/num2);
		}
		else if(opp.equals("Mod")) {
			System.out.print(num1%num2);
		}
		else {
			System.out.print("Invalid Input");
		}
		 
	}

}
