package javacode;

public class OddEvenInArray {

	public static void main(String[] args) {

		int a[]= {10,90,77,45};
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				System.out.println(a[i]);
			}
		}
		System.out.println("Even Number is arrays....");

			for(int i=0;i<a.length;i++)
			{
				if(a[i]%2!=0)
				{
					System.out.println(a[i]);
				}
				
			}
			System.out.println("Odd Number is arrays....");

		
		
	}

}
