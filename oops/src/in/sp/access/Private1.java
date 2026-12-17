package in.sp.access;

public class Private1 {
	private int a= 10;
	private int b =20;
	private String str ="abc";
	private void Main() {
		System.out.println(a+b);
		System.out.println(str);
		}
	void Main1() {
		System.out.println("a"+ (a+b));
		System.out.println("a"+ str);
		}
	public static void main(String[] args) {
		Private1 p = new Private1();
		p.Main();
	}

}
