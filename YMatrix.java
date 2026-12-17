import java.util.Scanner;
class YMatrix
{
public static void main(String s[])
{
int arr[][] = new int[3][3];
Scanner obj = new Scanner(System.in);
for(int i=0; i<3;i++)
{
for(int j=0; j<3; j++)
arr=obj.nextInt();
}

System.out.println("Matrix:" + (arr));
}
}