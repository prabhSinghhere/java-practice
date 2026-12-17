package in.sp.inheri;

class Main {
	void Mian()
	{
	System.out.println("Hello Main Class");
	}
	
	int Mian(int a, int b) {
		System.out.println(a+b);
		return a+b;
	}
}
public class Single extends Main  {
 public static void main(String[] args) {
	
	 Main m = new Main();
	 Single s = new Single();
	 s.Mian();
	 s.Mian(30,20);
	 
	 System.out.println("-----------------");
	 m.Mian();
	 m.Mian(10,20);
	 
}
}
