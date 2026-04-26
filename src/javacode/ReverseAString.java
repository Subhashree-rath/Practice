package javacode;

public class ReverseAString {

	public static void main(String[] args) {

      String str="ABCD";
        String rev=" ";
        
        /*1. using + (string concatenation operator
        int len=str.length();
        
        for(int i = len-1; i>=0;i--)
        {
        	rev= rev+ str.charAt(i);
        }
		System.out.println("Revrerse string is  "+ rev);*/
        
        /*2.using character array
        
        char a[]= str.toCharArray();
        int len= a.length;
        
        for(int i = len-1; i>=0;i--)
        {
        	rev = rev+a[i];
        }
        
		System.out.println("Revrerse string is  "+ rev);*/


        //3. Using StringBuffer
        
        StringBuffer sb=new StringBuffer(str);
		System.out.println(sb.reverse());

		
	}

}
