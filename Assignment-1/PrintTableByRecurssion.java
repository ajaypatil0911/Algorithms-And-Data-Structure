class Demo
{
	static void table(int n,int a)
	{
		if(a>10)
		{
			return;
		}
		else if(a<11)
		{
			System.out.println(n+" * "+a+" = "+n*a);
			table(n,a+1);
		}
		return;
	}
	public static void main(String args[])
	{
		int num=7;
		table(num,1);
	}
}