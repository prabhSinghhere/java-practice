package operator;
public class Factorial
 {
public static void main(String[] s)
{
int num = 5;
int fact = 1;
int i = 1;
while (i <= num) 
{
fact *= i;
 i++;
 }
System.out.println(fact);
}
}
