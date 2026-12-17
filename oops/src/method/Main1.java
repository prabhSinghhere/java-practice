package method;

public class Main1 {
	Main1()
	{
		
		System.out.println("Constructor");
		
	}
	Main1(int a, int b)
	
	{
		System.out.println(a+b);
		
	}
	public static void main(String args[])
	{
		Main1 M1 = new Main1();
		Main1 M2 = new Main1(10,20);
		
	}
}
