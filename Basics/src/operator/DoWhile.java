package operator;
public class DoWhile {
    public static void main(String[] s) {
     int i = 1;
     int rows = 5;
            do {
            int j = 1;
            do {
                System.out.print("*");
                j++;
            } 
  	while (j <= i);
            System.out.println();
            i++;
   } 
            while (i <= rows);
    }
}
