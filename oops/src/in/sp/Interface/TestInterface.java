
package in.sp.Interface;

interface Demo {
void Main();
}

interface Demo1  {
    void Main1();
}

class Demo3 implements Demo1, Demo {
public void Main() {
System.out.println("Main Mehtod Demo ");
}

public void Main1() {
System.out.println("Main Mehtod demo 1");
}
}

public class TestInterface  {

public void Main() {
System.out.println("Main Mehtod Demo ");
}

public void Main1() {
System.out.println("Main Mehtod demo 1");
}

public static void main(String[] args) {

TestInterface ti = new TestInterface();

ti.Main();

ti.Main1();
System.out.println("-------------------------------------------");
Demo3  d = new Demo3();
d.Main();
d.Main1();
}

}
