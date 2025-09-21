class Demo
{
	public static void main(String args[])
	{
		int[] arr={1,2,3,4,5};
		int[] brr=new int[5];
		
		for(int i=0;i<arr.length;i++)
		{
			 brr[i]=arr[i];
		}
		
		System.out.print("Source Array:");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]);
		}
		System.out.println();
		System.out.print("Destination Array:");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(brr[i]);
		}
	}
}