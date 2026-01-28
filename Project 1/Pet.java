/***************************************
Pet.java
Elizabeth Marticello
Due Date: 11-19-2023
IT 145 Foundations in App Development

EDIT 11-20-2023: Added more comments as requested. 
***************************************/

import java.util.Scanner;

public class Pet {

   private static String petType;         // Type will be either "Cat" or "Dog"
   private static String petName;
   private static int petAge;
   private static int dogSpaces = 30;     // I feel 'final int' should be used here, but the inheritance 
   private static int catSpaces = 12;     //... diagram has them as lowercase. So I'll stick to regular. 
   private static int daysStay;           // Represents how many days animal stays at business.
   private static double amountDue;       // Represents the amount the customer owes the business. 
   
   // Constructor
   public Pet(String petType, String petName, int petAge, int daysStay) {
      setPetType(petType);
      setPetName(petName);
      setPetAge(petAge);
      setDaysStay(daysStay);
   }
   
   // Pet Type
   public String getPetType() {
      return petType;
   }
   
   public void setPetType(String petType) {
      this.petType = petType;
   }
   
   // Pet Name
   public String getPetName() {
      return petName;
   }
   
   public void setPetName(String petName) {
      this.petName = petName;         
   }
   
   // Pet Age
   public int getPetAge() {
      return petAge;
   }
   
   public void setPetAge(int petAge) {
      this.petAge = petAge;
   }
   
   // Dog Spaces
   public int getDogSpaces() {
      return dogSpaces;
   }
   
   public void setDogSpaces(int dogSpaces) {
      this.dogSpaces = dogSpaces; 
   }
   
   // Cat Spaces
   public int getCatSpaces() {
      return catSpaces;
   }
   
   public void setCatSpaces(int catSpaces) {
      this.catSpaces = catSpaces;
   }
   
   // Days Stay
   public int getDaysStay() {
      return daysStay;
   }
   
   public void setDaysStay(int daysStay) {
      this.daysStay = daysStay;
   }
   
   // Amount Due
   public double getAmountDue() {
      return amountDue;
   }
   
   public void setAmountDue(double amountDue) {
      this.amountDue = amountDue;
   }
}//end Pet

 

   /*Although not required to test the above Pet class,
   you could create a Diver class with a main method. 
   This is what they may be talking about.

public class Driver {
   public static void main(String[] args) {
      // create a pet
      Pet pet1 = new Pet();

      // set Pet name
      pet1.setName("Fido");

      // get and print Pet Name
      System.out.println("Pet Name: "+ pet1.getName());

      //TODO test the reset of your setters and getters
   }
}
*/