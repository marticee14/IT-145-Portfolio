import java.util.Scanner; 
 
public class Prof_ParseStrings { 
   public static void main(String[] args) { 
      Scanner scnr = new Scanner(System.in); 
      String lineString = "";                                   
      String firstWord = ""; 
      String secondWord = ""; 
      int commaLocation = 0; 
      boolean inputDone = false;             // Flag to indicate next iteration 
       
      while (!inputDone) { 
         System.out.println("Enter input string: "); 
         lineString = scnr.nextLine(); 
 
         // If string does not contain comma and is not quit, then string format is incorrect 
         while ((lineString.indexOf(',') == -1) && (lineString.equals("q") == false)) { 
            System.out.println("Error: No comma in string"); 
            System.out.println("Enter input string: "); 
            lineString = scnr.nextLine(); 
         } 
 
          
         if (lineString.equals("q")) { 
          inputDone = true; 
         } 
         else { 
               //*****Add string parsing here***** 
               //     Use String methods in zyBooks sections 3.9, 3.10 & 3.12 
               //       indexOf to locate the position of the comma 
               //       substring to get the word before the comma 
               //       replace to remove the comma 
               //       substr and length to get the second word 
               //       then print the first and second word 
 
            } 
      } 
       
      return; 
   }   
} 
