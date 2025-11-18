import java.util.Scanner;
public class scanner {

   public static void main(String[] args)
         {
         Scanner scan = new Scanner(System.in);
         System.out.println("ssds");
         int num = scan.nextInt();
         int num2 = scan.nextInt();
         if (num > num2) {
            while (num != (num2 -1 )) {
               System.out.print(num + " ");
               num--;
               }
            }
          else if (num == num2) {
            System.out.println(num);
          }
         if (num2 > num) {
            while (num != (num2 +1 )) {
               System.out.print(num + " ");
               num++;
               }
            }

}
}

         
         
