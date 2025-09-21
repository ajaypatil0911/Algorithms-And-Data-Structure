class Demo
{
	public static void main(String args[])
	{
		int num=122,i,rev=0,r,temp;
		
		for(temp=num;num!=0;num=num/10)
		{
			r=num%10;
			rev=10*rev+r;
		}
		if(rev==temp)
			System.out.println("It is palindrome");
		else
			System.out.println("not palindrome");
		
	}
}