package operator;
public class TernaryOperator {
    public static void main(String[] args) {
        int age = 17;
        String status = (age >= 18) ? "Eligible to vote" : "Not eligible to vote";
        System.out.println("Voting status: " + status);
    }
}
