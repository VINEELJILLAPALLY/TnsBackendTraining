package com.kprit.tns.backendtraining.basics;
import java.util.*;

public class PositiveNegative {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("Number"  +num+  "is positive");
		}
		else if(num<0) {
			System.out.println("Number" +num+ "is Negative");
		}
		else {
			System.out.println("Number is Zero");
		}
	
	}

}
