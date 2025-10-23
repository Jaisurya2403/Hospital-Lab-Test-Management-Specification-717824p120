package program;

import 
java.time.LocalDate; 
public class Sample { 
private static int idCounter = 1; 
private final int id; // Made final for immutability 
private final LocalDate collectedDate; // Made final since collection date is set once 
public Sample() { 
this.id = idCounter++; this.collectedDate = 
LocalDate.now(); 
} 
public int getId() { return id; } 
public LocalDate getCollectedDate() { return collectedDate; } @Override 
public String toString() { 
return "Sample ID: " + id + ", Collected On: " + collectedDate; 
} 
}
