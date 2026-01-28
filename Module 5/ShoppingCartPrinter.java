import java.util.Scanner;
public class ShoppingCartPrinter {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      int i = 0;
      String productName;
      int productPrice = 0;
      int productQuantity = 0;
      int cartTotal = 0;
      int product1Total = 0;  //item1 quantity * price total
      int product2Total = 0;  //item2 quantity * price total
      int productsSum = 0;    //total cost of items- all quant and price included
      String catchEnterIssue = ""; // I have this issue with nextLine where the cursor skips ahead. this fixes the issue.
      ItemToPurchase item1 = new ItemToPurchase();
      ItemToPurchase item2 = new ItemToPurchase();

      // Get item 1 details from user, create itemToPurchase object
      // Get item 2 details from user, create itemToPurchase object
      //scnr.nextLine();  
      
      //Get info from input and assign to item1
      //This could have been a method....
      System.out.println("Item 1");
      System.out.println("Enter the item name: ");
      item1.setItemName(productName = scnr.nextLine());
      System.out.println("Enter the item price: ");
      item1.setItemPrice(productPrice = scnr.nextInt());
      System.out.println("Enter the item quantity: ");
      item1.setItemQuantity(productQuantity = scnr.nextInt());
      System.out.println(); 

      //Item 2
      //This could have been a method....
      System.out.println("Item 2");
      System.out.println("Enter the item name: ");
      catchEnterIssue = scnr.nextLine();
      item2.setItemName(productName = scnr.nextLine()); //
      System.out.println("Enter the item price: ");
      item2.setItemPrice(productPrice = scnr.nextInt());
      System.out.println("Enter the item quantity: ");
      item2.setItemQuantity(productQuantity = scnr.nextInt());
      System.out.println("");
      
            
      // Add costs of two items and print total
      product1Total = item1.getItemPrice() * item1.getItemQuantity();
      product2Total = item2.getItemPrice() * item2.getItemQuantity();
      productsSum = product1Total + product2Total;

      System.out.println("TOTAL COST");
      // item one information
      System.out.println(item1.getItemName() + " " + item1.getItemQuantity() + " @ $" + item1.getItemPrice() + " = $" + product1Total);
      // item two information
      System.out.println(item2.getItemName() + " " + item2.getItemQuantity() + " @ $" + item2.getItemPrice() + " = $" + product2Total);
      System.out.println("");
      // Total dollars
      System.out.println("Total: $" + productsSum);
      
      return;
   }
}