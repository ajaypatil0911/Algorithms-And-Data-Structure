import java.util.Scanner;
class Demo
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[5];
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("Sum Of Elements:"+sum);
		
		int avg=sum/arr.length;
		System.out.println("Average:"+avg);
	}
}