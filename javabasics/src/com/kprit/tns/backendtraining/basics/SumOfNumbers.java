package com.kprit.tns.backendtraining.basics;
import java.util.*;

public class SumOfNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		int sum=0;
		int i;
		for(i=0;i<=num;i++) {
			sum+=i;
			System.out.println("sum of first" +num+"is:"+sum);
			
		}
	}

}
