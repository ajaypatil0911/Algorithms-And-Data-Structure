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
		System.out.println("=========================");
		for(int i=arr.length-1;i>-1;i--)
		{
			System.out.println(arr[i]);
		}
	}
}