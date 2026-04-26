package javacode;

public class Prime {

	public static void main(String[] args) {

		int num=7;
		int count=0;
		
		if(num>1)
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
					count++;
			}
			if(count==2)
			{
				System.out.println(7 + " is a prime number");
			}
			else
			{
				System.out.println(7 + " is not a prime number");

			}
		}
		else
		{
			System.out.println(7 + " is a not prime number");	
		}
	}

}
