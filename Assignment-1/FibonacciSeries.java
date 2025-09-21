import java.util.*;
class Demo
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number=");
		int num=sc.nextInt();
		int a=0,b=1,c;
		System.out.print(a+" "+b);
		
		for(int i=1;i<num-1;i++)
		{
			c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
		}
	}
}