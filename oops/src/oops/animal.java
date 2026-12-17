package oops;

public class animal {
	public static void main(String[] s)
	{ 
		System.out.println("Non Veg animals");
		Non_Veg n = new Non_Veg();
		n.nonveg();
		System.out.println("----------------");
		
		System.out.println("Veg animals");
		Veg v = new Veg();
		v.veg();
		
		
	}

}
