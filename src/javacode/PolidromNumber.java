package javacode;

public class PolidromNumber {

	public static void main(String[] args) {

		String str ="ABCD";
		String rev=" ";
		String org_str=str;
		
		int len=str.length();
		for(int i = len-1; i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		if(org_str.equals(rev))
		{
			System.out.println("Is polindrom");
			
		}
		else
		{
			System.out.println("Is not polindrom");

		}
		
	}

}
