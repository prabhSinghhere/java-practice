package in.sp.inheri;

class newclass {
	
	void Main()
	{
		System.out.println("main method");
	}
}
class Main2 extends Demo1 {
	void Main() {
		System.out.println("main1 method");
	}
}

public class Inherit extends Main2
{
public static void main(String[] args) {
	Main2 m = new Main2();
	m.Main();
}
}
