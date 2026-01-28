/******************************************
* Dog.java
* Elizabeth Marticello
* Due Date: 12-10-23
* IT 145 Foundations in App Development
* This is Dog class. It extends from RescueAnimal.
******************************************/
public class Dog extends RescueAnimal {

    // Instance variable
    private String breed;

    // Constructor
    public Dog(String name, String breed, String gender, String age,
    String weight, String acquisitionDate, String acquisitionCountry,
	String trainingStatus, boolean reserved, String inServiceCountry) {
        setName(name);
        setBreed(breed); 
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);

    }

    // Breed
    public String getBreed() {
        return breed;
    }

    public void setBreed(String dogBreed) {
        breed = dogBreed;
    }

}
