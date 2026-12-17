package abc;
class Demo {
	int age = 21;
	String str = "abcc";
	
	void Main()
	{
		System.out.println(age);
		System.out.println(str);
		
		
	}
	
}
public class abc extends Demo {
	int age = 20;
	String str = "Prabh";
	
	void Main()
	{
		System.out.println(age);
		System.out.println(str);
		
		
	}
	void Display() {
		super.Main(); 
		System.out.println(super.age);
		System.out.println(super.str);
	
		System.out.println("--------------------------");
		Main(); 
		System.out.println(age);
		System.out.println(str);
		
	}
	
	public static void main(String[] args) {
		abc a = new abc();
		a.Display();
	}

}
