package operator;
public class UnaryOperators {
    public static void main(String[] args) {
        int a = 5;
        System.out.println("a++: " + (a++));  // Post-increment
        System.out.println("++a: " + (++a));  // Pre-increment
        System.out.println("a--: " + (a--));  // Post-decrement
        System.out.println("--a: " + (--a));  // Pre-decrement
        System.out.println("+a: " + (+a));    // Unary plus
        System.out.println("-a: " + (-a));    // Unary minus
    }
}
