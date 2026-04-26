package javacode;

public class Animal {
	
	public static void main(String [] args)
	{
		/*String str= "ANIMAL";
		String rev ="";
		
		int len=str.length()-1;
		
		for(int i=len; i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		
		System.out.println(rev);*/
		
		/*int num=1234;
		int rev_num=0 ;
	
			while(num!=0) {
			rev_num = rev_num*10+num%10;
			num=num/10;
		}
		System.out.println(rev_num);
	}
		
		int num=756;
		int count=0;
		
		while(num>0)
		{
             num=num/10;
             count++;
		}
		System.out.println(count);
	}
		
		int num=1234;
		int rev=0;
		
		int org_num=num;
		
		while(num!=0)
		{
			rev=rev*10 + num%10;
			num=num/10;
		}
		
		if(rev==org_num)
		{
			System.out.println("It is Polidrom No");
		}
		else
		{
			System.out.println("It is not polidrom No");
		}
		
		String str= "madam" ;   //"MANU";
		String rev="";
		
		String org_str=str;
		
		int len=str.length()-1;
		
		for(int i=len;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		
		if(rev.equals(org_str))
		{
			System.out.println("It is polidrom string");
		}
		else
		{
			System.out.println("It is not polidrom string");
		}
		
		int n1 =0 ,n2=1 , sum=0;
		System.out.println(n1 + " " + n2);
		
		for(int i=1;i<=10;i++)
		{
			sum= n1+n2;
			System.out.println(" " + sum);
			n1=n2;
			n2=sum;

		}
		
		int a=10,b=20;
		System.out.println(a + " " + b);
		
		int c=b;
		b=a;
		a=c;
		System.out.println(a + " " + b);
		
		int num =5;
		
		if (num%2!=0)
		{
			System.out.println( " odd" );

		}
		else
			System.out.println( " even" );
		
		int num =4;
		int fac =1;
		
		for(int i=1;i<=num;i++)
		{
			fac=fac*i;
		}
		System.out.println(fac);
		
		int a[]= {100,10,70,6}; 
		int max =a[0];
		
		for(int i = 1;i<a.length;i++)
		{
			if (a[i]>max)
			{
				max = a[i];
			}
		}
		
		System.out.println(max);
		
		int a[]= {100,10,70,6}; 
       int min =a[0];
		
		for(int i = 1;i<a.length;i++)
		{
			if (a[i]<min)
			{
				min = a[i];
			}
		}
		
		System.out.println(min);
		
		int num = 166735906;
		
		int even_count=0;
		int odd_count=0;
		
		while(num>0)
		{
			int rem= num%10;
			
			if(rem%2==0)
			{
				even_count++;
			}
			else
			{
				odd_count++;
			}
			num=num/10;
		}
		
		System.out.println(even_count);
		System.out.println(odd_count);

		
        int num=12345;
        int sum =0;
        
       while(num>0)        {
        	sum=sum+num%10;
        	num=num/10;
        }
        System.out.println(sum);*/


		int num =4;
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
				System.out.println("prime");
			}
			else
			{
				System.out.println("not");
			}
			
		}
		else
		{
			System.out.println("not prime");
		}
		
	
		
		
		
	}
}
