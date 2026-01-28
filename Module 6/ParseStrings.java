/*************************************************
*Elizabeth Marticello
*IT 145
*Due Date: 12-03-23

TODO
   - Prompt the user for a string that contains two strings 
      separated by a comma.
   - Report an error if the input string does not contain a 
      comma. Continue to prompt until a valid string is entered. 
      Note: If the input contains a comma, then assume that the 
      input also contains two strings.
   - Extract the two words from the input string and remove any 
      spaces. Store the strings in two separate variables and 
      output the strings.
   - Using a loop, extend the program to handle multiple lines of 
      input. Continue until the user enters q to quit.
*************************************************/

import java.util.Scanner;

public class ParseStrings {   
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);      
      String firstWord = "";
      String secondWord = "";
      String fullLine = "";
      int commaLocation = 0;
      boolean exit = false;
      
      
      while (!exit) {
         System.out.println("Enter input string: ");
         fullLine = scnr.nextLine();
         
         //loop to check for comma or quit
         while((fullLine.indexOf(',') == -1) && (fullLine.equalsIgnoreCase("q") == false)) {
            System.out.println("Error: No comma in string"); 
            System.out.println("Enter input string: "); 
            fullLine = scnr.nextLine(); 
         }
         
         if (fullLine.equalsIgnoreCase("q")) {
            exit = true;
         }
         else {
            commaLocation = fullLine.indexOf(','); //finds comma
            firstWord = fullLine.substring(0, commaLocation); //captures first word from fullLine
            if (firstWord.charAt(firstWord.length() - 1) == ' ') { //removes whitespace
               firstWord = firstWord.substring(0, firstWord.length() - 1);
            }
            System.out.println("First word: " + firstWord); 
            secondWord = fullLine.substring(commaLocation + 1, fullLine.length());
            if (secondWord.charAt(0) == ' ') {  //removes whitespace
               secondWord = secondWord.substring(1);
            }
            System.out.println("Second word: " + secondWord);
            System.out.println("");
            System.out.println("");
         }
      }//end while
   }//end main
}//end ParseStrings.java