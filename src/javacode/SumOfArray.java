package javacode;

public class SumOfArray {

	public static void main(String[] args) {

		int a[]= {10,20,80,50};
		int sum=0;
		
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
	    System.out.println("Sum of array is " +sum);
	}

}
