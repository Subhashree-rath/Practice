package javacode;

public class SwapTwoNumbers {

	public static void main(String[] args) {

		int a=10; int b=20;
		System.out.println(" Before Swapping ....." + a +" " + b);
		
		/* 1. using third variable 
		int t =b;
		b=a;
		a=t;
		
		System.out.println(" After Swapping ....." + a +" "+ b);
		
		*/
		
		/* 2. without using third variable(using + & -)
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(" After Swapping ....." + a +" "+ b);
*/
		
		/*3.without using third variable(using * & /)
		
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println(" After Swapping ....." + a +" "+ b);*/
		
		/*4. Using bitwise
		
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println(" After Swapping ....." + a +" "+ b);
		*/
		
		//5. Single Statement
		
		b=a+b-(a=b);
		System.out.println(" After Swapping ....." + a +" "+ b);

		
		
		

		
	}

}
