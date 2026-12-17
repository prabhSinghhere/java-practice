package operator;
public class ShiftOperators {
    public static void main(String[] args) {
        int a = 8; // 1000 in binary
        System.out.println("a << 2: " + (a << 2)); // 32
        System.out.println("a >> 2: " + (a >> 2)); // 2
        System.out.println("a >>> 2: " + (a >>> 2)); // 2 (logical shift)
    }
}
