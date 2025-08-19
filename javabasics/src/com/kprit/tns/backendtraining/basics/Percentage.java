package com.kprit.tns.backendtraining.basics;
import java.util.*;

public class Percentage {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the percentage:");
		int per=sc.nextInt();
		if(per>=90) {
			System.out.println("Grade is A");
		}
		else if(per<=89 && per>=80) {
			System.out.println("Grade is B");
		}
		else if(per<=79 && per>=70) {
			System.out.println("Grade is C");
		}
		else {
			System.out.println("Fail");
		}
	}

}
