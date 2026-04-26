package javacode;

import java.util.Scanner;

public class LargestOf3Num {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter first Number ");
		int num1=sc.nextInt();
		
		System.out.println("Enter second Number ");
		int num2=sc.nextInt();
		
		System.out.println("Enter thrid Number ");
		int num3=sc.nextInt();
		
		/*if(num1>num2 && num1>num3)
		{
			System.out.println(num1 +" is the Largest Number ");
		}
		else if(num2>num1 && num2>num3)
		{
			System.out.println(num2 +" is the Largest Number ");
		}
		else
		{
			
				System.out.println(num3 +" is the Largest Number ");
			
		}*/
		int lag = (num1 > num2) ? (num1 > num3 ? num1 : num3) : (num2 > num3 ? num2 : num3);
		System.out.println( lag + " is the largest Number ");
		
	}

}
