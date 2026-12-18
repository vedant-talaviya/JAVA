import java.util.Scanner;
class swap
{
	public static void main(String args[])
	{
		int c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of A : ");
		int a=sc.nextInt();
		System.out.println("Enter value of B : ");
		int b=sc.nextInt();
		c=a;
		a=b;
		b=c;
		System.out.println("After swapping the value of A"+a);
		System.out.println("After swapping the value of B"+b);

	}
}