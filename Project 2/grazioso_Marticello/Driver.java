/******************************************
* Driver.java
* Elizabeth Marticello
* Due Date: 12-10-23
* IT 145 Foundations in App Development
* This is Driver.java. It utilizes the Dog.java, Monkey.java,
   and RescueAnimal.java . This class will have a menu loop
   that gives the user many options, all pertaining to the 
   ArrayList that holds information on the various Dogs and 
   Monkeys. 
******************************************/

import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
   private static ArrayList<Dog> dogList = new ArrayList<Dog>();
   private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();

   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);

      initializeDogList();
      initializeMonkeyList();
      char userMenuOption = '0';
      boolean quit = false;
        
      while (!quit) {
         displayMenu();
         userMenuOption = scnr.next().charAt(0);
         
         switch (userMenuOption) {
            //Intake a new dog
            case '1':
               System.out.println("You entered: " + userMenuOption);
               intakeNewDog(scnr);
               break;
            
            //Intake a new monkey
            case '2':
               System.out.println("You entered: " + userMenuOption);
               intakeNewMonkey(scnr);
               break;
         
            //Reserve an animal
            case '3':
               System.out.println("You entered: " + userMenuOption);
               reserveAnimal(scnr);
               break;         
         
            //Print a list of all dogs. 
            case '4':
               System.out.println("You entered: " + userMenuOption);
               printAnimals(userMenuOption);
               break;
         
            //Print a list of all monkeys. 
            case '5':
               System.out.println("You entered: " + userMenuOption);
               printAnimals(userMenuOption);
               break;         
         
            //Print a list of all animals that are not reserved. 
            case '6':
               System.out.println("You entered: " + userMenuOption);
               printAnimals(userMenuOption);
               break;         
         
            //Quit the loop
            case 'q':
            case 'Q':
               quit = true;
               break;
            
            //Invalid selection.
            default:
               System.out.println("Invalid selection. Please try again.");
               break;
               
         }//end switch
      }//end while (!quit)
      
      System.out.println("Goodbye.");
      
   }//end main
   
   // This method prints the menu options
   public static void displayMenu() {
      System.out.println("\n\n");
      System.out.println("\t\t\t\tRescue Animal System Menu");
      System.out.println("[1] Intake a new dog");
      System.out.println("[2] Intake a new monkey");
      System.out.println("[3] Reserve an animal");
      System.out.println("[4] Print a list of all dogs");
      System.out.println("[5] Print a list of all monkeys");
      System.out.println("[6] Print a list of all animals that are not reserved");
      System.out.println("[q] Quit application");
      System.out.println();
      System.out.println("Enter a menu selection");
   }

   
   //Adds dogs to a list for testing
   //Optional for testing
   public static void initializeDogList() {
      Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
      Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
      Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

      dogList.add(dog1);
      dogList.add(dog2);
      dogList.add(dog3);
   }

   //Adds monkeys to a list for testing
   //Optional for testing
   public static void initializeMonkeyList() {
      Monkey monkey1 = new Monkey("Garbanzo", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States", "1.2", "3.4", "4.5", "Capuchin");
      Monkey monkey2 = new Monkey("Teeny", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", true, "United States", "1.2", "3.4", "4.5", "Marmoset");
      Monkey monkey3 = new Monkey("Chimichanga", "female", "4", "25.6", "12-12-2019", "Canada", "in service", false, "Canada", "1.2", "3.4", "4.5", "Tamarin");
      
      monkeyList.add(monkey1);
      monkeyList.add(monkey2);
      monkeyList.add(monkey3);
   }

   public static void intakeNewDog(Scanner scnr) {
      System.out.println("What is the dog's name?");
      scnr.nextLine(); 
      String name = scnr.nextLine();
      
      for(Dog dog: dogList) {
         if(dog.getName().equalsIgnoreCase(name)) {
            System.out.println("This dog is already in our system.");
            return; 
         }
      }
      
      System.out.print("Breed: ");
      String breed = scnr.nextLine();
      
      System.out.print("Gender: ");
      String gender = scnr.nextLine();
        
      System.out.print("Age: ");
      String age = scnr.nextLine();
        
      System.out.print("Weight: ");
      String weight = scnr.nextLine();
        
      System.out.print("Acquisition date: ");
      String acquisitionDate = scnr.nextLine();
        
      System.out.print("Acquisition country: ");
      String acquisitionCountry = scnr.nextLine();
                
      System.out.print("Training status: ");
      String trainingStatus = scnr.nextLine();
        
      System.out.print("Reserved (1 for true, 0 for false): ");
      String choice = scnr.nextLine();
      boolean reserved;
      if (choice.equals("1")) {
         reserved = true;
      }
      else {
         reserved = false;
      }
        
      System.out.println("In service country: ");
      String inServiceCountry = scnr.nextLine();
        
      Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, reserved, inServiceCountry);
      dogList.add(newDog);

      System.out.println("Your entry has been added to the Dog List");
   }
   
   public static void intakeNewMonkey(Scanner scnr) {
      System.out.print("What is the monkey's name?");
      scnr.nextLine(); 
      String name = scnr.nextLine();
      for(Monkey monkey: monkeyList) {
         if(monkey.getName().equalsIgnoreCase(name)) {
            System.out.println("This monkey is already in our system.");
            return;
         }
      }
              
      System.out.print("Gender: ");
      String gender = scnr.nextLine();
        
      System.out.print("Age: ");
      String age = scnr.nextLine();
        
      System.out.print("Weight: ");
      String weight = scnr.nextLine();
        
      System.out.print("Acquisition date: ");
      String acquisitionDate = scnr.nextLine();
        
      System.out.print("Acquisition country: ");
      String acquisitionCountry = scnr.nextLine();
                
      System.out.print("Training status: ");
      String trainingStatus = scnr.nextLine();
        
      System.out.print("Reserved (1 for true, 0 for false): ");
      String choice = scnr.nextLine();
      boolean reserved;
      if (choice.equals("1")) {
         reserved = true;
      }
      else {
         reserved = false;
      }
        
      System.out.println("In service country: ");
      String inServiceCountry = scnr.nextLine();

      System.out.print("Tail length: ");
      String tailLength = scnr.nextLine();
      
      System.out.print("Height: ");
      String height = scnr.nextLine();

      System.out.print("Body Length: ");
      String bodyLength = scnr.nextLine();
        
      System.out.print("Species: ");
      String species = scnr.nextLine();
        
      //Create an array entry and add to existing arraylist.
      Monkey newMonkey = new Monkey(name, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, reserved, inServiceCountry, tailLength, height, bodyLength, species);
      monkeyList.add(newMonkey);
      
      System.out.println("Your entry has been added to the Monkey List");
   }//end intakeNewMonkey

   public static void reserveAnimal(Scanner scnr) {
      scnr.nextLine();
      System.out.println("Enter animal type: ");
      String animalType = scnr.nextLine();
      
      if (animalType.equalsIgnoreCase("Monkey")) {
         System.out.println("Enter the monkey's country of acquisiton: ");
         String country = scnr.nextLine();
         for(Monkey obj: monkeyList) {
            if(obj.getAcquisitionLocation().equalsIgnoreCase(country)) {
               obj.setReserved(true);
               System.out.println("This monkey is now reserved.");
               return;
            }
         }
         
      System.out.println("The monkey entered is not in the list");
      
      }//end if
      
      else if (animalType.equalsIgnoreCase("Dog")) {
         System.out.println("Enter the dog's country of acquisition: ");
         String country = scnr.nextLine();
         for(Dog obj: dogList) {
            if(obj.getAcquisitionLocation().equalsIgnoreCase(country)) {
               obj.setReserved(true);
               System.out.println("This dog is now reserved.");
               return;
            }
         }
      
      System.out.println("The dog entered is not in the list");
      
      }//end else if  
      
      else {
         System.out.println("Animal type not found.");
      }
      
   }//end reserveAnimal

   /* 
	   - You only have to fully implement ONE of these lists. 
      - Unselected list can have a print statement saying "This option needs to be implemented".
	   - To score "exemplary" you must correctly implement the "available" list.
   */
   public static void printAnimals(char menuOption) {
      switch (menuOption) {
         //Prints list of dogs
         case '4':
         //Prints list of monkeys
         case '5':
            System.out.println("This option needs to be implemented.");
            break;
         
         //Prints all "available" list
         case '6':
            for (int i = 0; i < dogList.size(); i++) {
               //Prints dogs "in service" and "not reserved"
               if ((dogList.get(i).getTrainingStatus().equals("in service")) && (dogList.get(i).getReserved() == false)) {
                    System.out.println(dogList.get(i));
               }
            }
            
            for (int i = 0; i < monkeyList.size(); i++) {
               //Prints monkeys "in service" and "not reserved"
               if ((monkeyList.get(i).getTrainingStatus().equalsIgnoreCase("in service")) && (monkeyList.get(i).getReserved() == false)) {
                  System.out.println(monkeyList.get(i));
                  System.out.println(monkeyList.get(i));
               }
            }
            
            break; //end '6'
            
         default:
            System.out.println("Invalid selection. Please try again.");
            break;
         
      }//end switch
   }//end printAnimals
   
}//end Driver

