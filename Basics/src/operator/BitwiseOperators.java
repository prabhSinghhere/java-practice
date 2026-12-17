package operator;
public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 5, b = 3;
        System.out.println("a & b: " + (a & b));  // AND
        System.out.println("a | b: " + (a | b));  // OR
        System.out.println("a ^ b: " + (a ^ b));  // XOR
        System.out.println("~a: " + (~a));        // NOT
    }
}