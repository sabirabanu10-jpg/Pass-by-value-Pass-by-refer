import java.util.Scanner;
class PassbyRefference
{
	static Scanner sc=new Scanner(System.in);
	void insert(int arr[])
	{
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Enter the "+i+"the value is:");
			arr[i]=sc.nextInt();
		}
		
	}
	void display(int arr1[])
	{
		for(int i=0;i<arr1.length;i++)
		{
			System.out.println("After change passbyReference:"+arr1[i]);
			
		}
		
					System.out.println();
	}
	void change(int arr2[])
	{
if(arr2.length>=3)
		{
		arr2[0]=10;
		arr2[1]=20;
		arr2[2]=50;

					
	}
			
	}
	
	public static void main(String [] args)
	{
		
		System.out.println("Enter the size :");
		int size =sc.nextInt();
		int age[]=new int[size];
		PassbyRefference tt=new PassbyRefference();
	
		tt.insert(age);
		tt.change(age);
		tt.display(age);
		
		
	}
}