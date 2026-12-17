package oops;

class NonVegAnimal {
void nveg()
{
	String a ="Lion";
	String b ="Tiger";
	System.out.println(a);
	System.out.println(b);
	System.out.println("-------------------");
	
}
}
class VegAnimal{
void aveg()
{
	System.out.println("Veg animals");
	String c ="Elephant";
	String d ="Zebra";
	System.out.println(c);
	System.out.println(d);
	
}
}
 public class animals
 {
public static void main(String[] s)
{
	System.out.println("Non veg animals");
	NonVegAnimal n = new NonVegAnimal();
	n.nveg();
	
	
	
    VegAnimal v = new VegAnimal();
    v.aveg();
    
    
    
    
}
}