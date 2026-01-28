import java.util.Scanner;

public class LabProgram {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      String userText;
      int textLength = 0;
      int counter = 0; 
      
   
      userText = scnr.nextLine();
      // TEST System.out.println(userText.length());
      textLength = userText.length();
      // TEST System.out.println(textLength);
      
      
      for (int i = 0; i < textLength; ++i) {
         char currentChar; 
         currentChar = userText.charAt(i);
         // TEST System.out.print(currentChar);
         
         //IF A ' ', '.', '!', or ',' IS BADDIE
         if (Character.isLetter(currentChar)) {  
            counter++;
         }
         else if (Character.isDigit(currentChar)) {
            counter++;
         }
         else if (currentChar == '?') {
            counter++;
         }
         else {
            
         } 
      }
      
      
      
      System.out.print(counter);
   }
}