import java.util.Scanner;
class PassbyValue
{
	void sum(int a,int b)
	{
		a=10;
		System.out.println("After call the function :"+(a+b));
		
	}
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the a value");
		int a=sc.nextInt();
		System.out.println("Enter the b value");
		int b=sc.nextInt();
	PassbyValue  t=new PassbyValue ();
		System.out.println("Before call the function :"+(a+b));
		t.sum(a,b);
		
		
	}
}