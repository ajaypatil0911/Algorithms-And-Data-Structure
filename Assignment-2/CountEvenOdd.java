import java.util.Scanner;
class Demo
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int[] arr=new int[size];
		
		int evenctr=0,oddctr=0;
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
				evenctr++;
			else
				oddctr++;
		}
		System.out.println("Even:"+evenctr+" Odd:"+oddctr);
	}
}