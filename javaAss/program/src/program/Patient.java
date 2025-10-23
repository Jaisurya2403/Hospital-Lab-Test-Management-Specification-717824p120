package program;
public class Patient {   
    private static int idCounter = 1;   
    private final int id;               // Unique patient ID   
    private final String name;   
    private final int age;   
    private final String gender;   
 
    // Constructor 
    public Patient(String name, int age, String gender) {   
        if (name == null || name.trim().isEmpty()) {   
            throw new IllegalArgumentException("Patient name cannot be empty.");   
        }   
        if (age <= 0 || age > 120) {   
            throw new IllegalArgumentException("Invalid age entered.");   
        }   
        if (gender == null || gender.trim().isEmpty()) {   
            throw new IllegalArgumentException("Gender cannot be empty.");   
        }   
 
        this.id = idCounter++;   
        this.name = name.trim();   
        this.age = age;   
        this.gender = gender.trim();   
    }   
 
    // Getters 
    public int getId() {   
 
     return id;   
    }   
 
    public String getName() {   
        return name;   
    }   
 
    public int getAge() {   
        return age;   
    }   
 
    public String getGender() {   
        return gender;   
    }   
 
    // toString() for display 
    @Override   
    public String toString() {   
        return String.format("Patient[ID: %d, Name: %s, Age: %d, Gender: %s]",   
                id, name, age, gender);   
    }   
}