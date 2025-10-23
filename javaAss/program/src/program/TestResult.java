package program;

import 
java.time.LocalDate; 
public class TestResult { 
private static int idCounter = 1; 
private final int id; // Made final for immutability private 
final String resultValue; // Made final private final 
LocalDate resultDate; // Made final 

public TestResult(String resultValue) { this.id 
= idCounter++; 
this.resultValue = resultValue; this.resultDate 
= LocalDate.now(); 
} 
public int getId() { return id; } 
public String getResultValue() { return resultValue; } public 
LocalDate getResultDate() { return resultDate; } @Override 
public String toString() { 
return "Result ID: " + id + ", Value: " + resultValue + ", Date: " + resultDate; 
} 
}