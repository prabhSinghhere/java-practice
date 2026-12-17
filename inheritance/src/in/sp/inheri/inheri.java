package in.sp.inheri;

class Demo
{
	Demo()
	{
		System.out.println("Class Demo");
	}
		
	}
	class abc extends Demo {
		abc()
		{
			System.out.println("Class Main1");
		}
	}
public class inheri extends Main1 {
	public static void main(String[] args) {
		Demo d = new Demo();
	    abc m = new abc();
		
	}
}

