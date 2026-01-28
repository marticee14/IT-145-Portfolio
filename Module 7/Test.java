import java.util.Scanner;
import java.lang.Math;

public class Test {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      
      double userDouble = 0.0;
      int userDoubleRounded = 0;
      int userInt = 0;
      
      System.out.print("Enter a double: ");
      userDouble = scnr.nextDouble();
      
      userInt = (int)userDouble;
      userDoubleRounded = (int)Math.round(userDouble);
      //System.out.println(userDouble + " , " + userInt + " , " + userDoubleRounded);
      //System.out.println("int is: " + userInt);
      //System.out.println("answer is: " + (userInt + 1));
      
      System.out.println(Math.ceil(userDouble));

   }
}