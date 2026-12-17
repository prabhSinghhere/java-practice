package in.sp.multipal;

interface Multipal1 {
	void Main1();
}

interface Multipal2 {
	void Main();
}
public class Multipal implements Multipal1, Multipal2
{
public void Main1()
{
	System.out.println("Hello World");
	
}
public void Main() {
	System.out.println("Hello World");
	
}
public static void main(String[] args) {
	Multipal m = new Multipal();
	m.Main();
	m.Main();
	}
}
