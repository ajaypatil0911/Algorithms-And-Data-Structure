class Demo
{
	static int demo(int n)
	{
		if(n<=1)
		{
			return n;
		}
		return demo(n-1)+demo(n-2);
			
	}
	 
	public static void main(String args[])
	{
		int num=5;
		for(int i=0;i<=num;i++)
		{
			System.out.print(demo(i)+" ");
		}
	}
}