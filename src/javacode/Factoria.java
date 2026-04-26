package javacode;

public class Factoria {
	
	public static void main(String[] args)
	{
		int n =5;
		long fac=1;
		
		for(int i=1; i<=n; i++)
		{
			fac = fac*i;
		}
		System.out.println(fac);

		
	}

}
