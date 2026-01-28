/*****************************
* Paint2.java
* Elizabeth Marticello
* IT 145 Found in App Dev
* Due Date: 12-10-23
* Review the code for the Paint2.java class, looking for the comment:
   //Complete this code block. Here, you will implement your selected method 
      so that your program meets the required functionality. 
   - The program should do the following:
      - Calculate the number of paint cans needed to paint the wall.
      - Round up to the nearest integer. Use the test cases to check your work.
      - Output the number of cans needed for the user.
*  - TIP: When implementing your selected method from the Math class, 
      use the syntax Math.methodname(). For example, if you decided to use the 
      absolute value method, you would write the following code: Math.abs().
* Test with:
   - 30,    25    = 3.0
   - 7.5,   22.8  = 55.0
   - 20,    35    = 2.0
   - 25.4,  21.6  = 2.0
******************************/
import java.util.Scanner;
import java.lang.Math;

public class Paint2 {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);
        double wallHeight = 0.0;
        double wallWidth = 0.0;
        double wallArea = 0.0;
        double gallonsPaintNeeded = 0.0;

        final double squareFeetPerGallons = 350.0;
        final double gallonsPerCan = 1.0;

        // Prompt user to input wall's height
        System.out.println("Enter wall height (feet): ");
        wallHeight = scnr.nextDouble();


        // Prompt user to input wall's width
        System.out.println("Enter wall width (feet): ");
        wallWidth = scnr.nextDouble();

        // Calculate and output wall area
        wallArea = wallHeight * wallWidth;
        System.out.println("Wall area:  " + wallArea + " square feet");

        // Calculate and output the amount of paint in gallons needed to paint the wall
        gallonsPaintNeeded = wallArea / squareFeetPerGallons;
        System.out.println("Paint needed: " + gallonsPaintNeeded + " gallons");

        // Calculate and output the number of paint cans needed to paint the wall,
        System.out.print("Cans needed: " + Math.ceil(gallonsPaintNeeded) + " can(s)");
        
    }
}
