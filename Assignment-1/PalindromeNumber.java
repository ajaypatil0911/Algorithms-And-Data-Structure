import java.util.*;
class Demo
{
	public static void main(String args[])
	{
		int rev=0,r,temp;
		
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		
		for(temp=num;num!=0;num=num/10)
		{
			r=num%10;
			rev=10*rev+r;
		}
		if(rev==temp)
			System.out.println("Palindrome Number");
		else
			System.out.println("Not Palindrome Number");
	}
}