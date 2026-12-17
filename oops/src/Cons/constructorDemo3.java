package Cons;

public class constructorDemo3 {
	{
		System.out.println(" I am constructor");
		
	}
	constructorDemo3()
	{
		System.out.println("I am a constructor");
		
	}
	{
		System.out.println("I am a constructor");
	}
	constructorDemo3(int rollno, String name)
	{
		System.out.println("I am a constructorDemo3");
		System.out.println("Roll no"+ rollno);
		System.out.println("Name"+ name);
	}
public static void main(String[] args) {
	
	constructorDemo1 cd = new constructorDemo1();
	constructorDemo2 cd1 = new constructorDemo2(10,20);
	constructorDemo3 cd2 = new constructorDemo3(101, "Prabh");
	System.out.println("-----------------------------------------");
	constructorDemo3 cd3 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd4 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd5 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd6 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd7 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd8 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	System.out.println("-----------------------------------------");
	constructorDemo3 cd9 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	
	constructorDemo3 cd10 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	constructorDemo3 cd11 = new constructorDemo3();
	System.out.println("-----------------------------------------");
	System.out.println("-----------------------------------------");
	constructorDemo3 cd12 = new constructorDemo3();

}
}
