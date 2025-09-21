import java.util.*;
class Demo
{
	public static void main(String args[])
	{
		int num,r,sum;
		sum=0;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number=");
		num=sc.nextInt();
		
		for(int i=num;i>0;i=i/10)
		{
			r=i%10;
			sum=sum+(r*r*r);
		}
		if(sum==num)
			System.out.println("true");
		else
			System.out.println("false");
	}
}