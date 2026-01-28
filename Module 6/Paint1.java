/**************************************
*Elizabeth Marticello
*IT 145 
*Due Date: 12-03-23
*Paint1.java
*TODO. Fix the three errors. If you have found and fixed all the errors, 
   your output should exactly match the sample.
   INPUT:   30
            25
   OUTPUT:  Wall area: 750.0 square feet
            Paint needed: 2.142857142857143

*TODO. Add loops to validate all user input and handle exceptions 
   so that code passes all test cases by completing the following:
      - Review the code, looking for the two code blocks where user input is required.
      - Implement a do-while loop in both blocks of cdoe to ensure that input is valid 
         and any exceptions are handled.
      - Use the 2 following sets of input to test your program. Since these inputs are 
         invalid, your program should respond to each by prompting the user to enter 
         valid input. This should continue to loop until valid input is recieved. 
         - INPUT: thirty   INPUT:   30
                  25                0
         - Why is '0' invalid? What is the user being asked to input?

*Rubric:
   - Debugging. Debugs the class so no errors remain and all calculations work correctly
   - Input Validation and Exception Handling: Adds loops to validate all user input and 
      handle exceptions so that code passes all teset cases.  
**************************************/

import java.util.Scanner;

public class Paint1 {

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        double wallHeight = 0.0;
        double wallWidth = 0.0;
        double wallArea = 0.0;
        double gallonsPaintNeeded = 0.0;
        
        final double squareFeetPerGallons = 350.0;
        
        // Prompt user to input wall's height
        do {
        System.out.println("Enter wall height (feet) as a double: ");
            if (scnr.hasNextDouble()) {
               wallHeight = scnr.nextDouble();
               if (wallHeight == 0.0) {
                  System.out.println("Double entered cannot be 0.");
               }
               if (wallHeight < 0.0) {
                  System.out.println("Double entered must be greater than 0.");
               }
            }
            else {
               System.out.println("Invalid input.");
               scnr.next();   //should remove the incorrect input, right?
            }
        } while ((wallHeight == 0.0) || (wallHeight < 0.0));

        // Prompt user to input wall's width
        do {
        System.out.println("Enter wall width (feet): ");
            if (scnr.hasNextDouble()) {
               wallWidth = scnr.nextDouble();
               if (wallWidth == 0.0) {
                  System.out.println("Double entered cannot be 0.");
               }
               if (wallWidth < 0.0) {
                  System.out.println("Double entered must be greater than 0.");
               }
            }
            else {
               System.out.println("Invalid input.");
               scnr.next();   //should remove the incorrect input, right?
            }
        } while ((wallWidth == 0.0) || (wallWidth < 0.0));
        
        // Calculate and output wall area
        wallArea = wallHeight * wallWidth;
        System.out.println("Wall area:  " + wallArea + " square feet");

        // Calculate and output the amount of paint (in gallons) needed to paint the wall
        gallonsPaintNeeded = wallArea/squareFeetPerGallons;
        System.out.println("Paint needed: " + gallonsPaintNeeded + " gallons");

    }//end main
}//end Paint.java
