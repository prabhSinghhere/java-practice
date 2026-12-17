import java.util.Scanner;
class Matrix
{
public static void main(String args[])
{
int arr[][];
Scanner sc = new Scanner(System.in);

arr = new int[3][4];

System.out.println("Enter your input number");

for(int i = 0; i<=2; i++)
{
for(int j = 0; j<=3; j++)
{
   arr[i][j] = sc.nextInt();
}
}

System.out.println("Enter your output number");

for(int i = 0; i<=2; i++) 
{
for(int j = 0; j<=3; j++) 
{
  System.out.print(arr[i][j] + " "); 
}
System.out.println();
}
}
}