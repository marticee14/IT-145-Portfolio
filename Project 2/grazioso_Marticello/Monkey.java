/***************************************
* Monkey.java
* Elizabeth Marticello
* Due Date: 12-10-23
* IT 145 Foundations in App Development
* This is Monkey.java. It extends from RescueAnimal.
***************************************/

import java.util.Scanner;

public class Monkey extends RescueAnimal{

   private String breed;               
   private String tailLength;    
   private String height;
   private String bodyLength;
   private String species;
   
   // Constructor
   //TODO: Add tailLength, height, bodyLength, and species
    public Monkey(String name, /*String breed, */String gender, String age,
    String weight, String acquisitionDate, String acquisitionCountry,
	 String trainingStatus, boolean reserved, String inServiceCountry,
    String tailLength, String height, String bodyLength, String species) {
      setName(name);
      //setBreed(breed); 
      setGender(gender);
      setAge(age);
      setWeight(weight);
      setAcquisitionDate(acquisitionDate);
      setAcquisitionLocation(acquisitionCountry);
      setTrainingStatus(trainingStatus);
      setReserved(reserved);
      setInServiceCountry(inServiceCountry);
      setTailLength(tailLength);
      setHeight(height);
      setBodyLength(bodyLength);
      setSpecies(species);

    }


   /* Breed
    public String getBreed() {
        return breed;
    }

    public void setBreed(String monkeyBreed) {
        breed = monkeyBreed;
    }
   */
   
   // Monkey Specific
   // TailLength
   public String getTailLength() {
      return tailLength;
   }
   
   public void setTailLength(String monkeyTailLength) {
      tailLength = monkeyTailLength;
   }
   
   // Height
   public String getHeight() {
      return height;
   }
   
   public void setHeight(String monkeyHeight) {
      height = monkeyHeight;
   }
   
   // BodyLength
   public String getBodyLength() {
      return bodyLength;
   }
   
   public void setBodyLength(String monkeyBodyLength) {
      bodyLength = monkeyBodyLength;
   }
   
   // Species
   public String getSpecies() {
      return species;
   }
   public void setSpecies(String monkeySpecies) {
      species = monkeySpecies;
   }
   
}//end Monkey{}
