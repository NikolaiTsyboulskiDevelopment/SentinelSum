import java.util.Scanner;
public class rangeFndr {
   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int num = scan.nextInt();
      int num2 = scan.nextInt();
      
      System.out.print(Math.abs(num-num2));
  }
}