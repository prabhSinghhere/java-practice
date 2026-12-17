package hierar;

class Hier {
	void Hier() {
		System.out.println("It is Hier Class");
	}
}
 class B extends Hier {
	 void main() {
		 System.out.println("It is class B");
	 }
 }
 
 class C extends Hier {
	 void main() {
		 System.out.println("It is class C");
	 }
 }
 class D extends Hier {
	 void main() {
		 System.out.println("It is class D"); 
	 }
 }
public class A extends Hier {
	void display() {
		System.out.println("It is class A");
	}
    public static void main(String[] args) {
		A a = new A();
		B b = new B();
	}
}
