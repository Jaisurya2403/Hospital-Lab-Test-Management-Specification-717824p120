package program;

public 
class TestOrderItem { 
private final LabTest labTest; 
private Sample sample; private 
TestResult result; 
public TestOrderItem(LabTest labTest) { this.labTest = 
labTest; 
} 
public LabTest getLabTest() { return labTest; } public 
Sample getSample() { return sample; } public 
TestResult getResult() { return result; } public boolean 
addSample(Sample sample) { 
if (this.sample == null) { 
this.sample = sample; return 
true; 
} 
return false; 
} 
public boolean addResult(TestResult result) { if 
(this.sample != null && this.result == null) { 
this.result = result; 
return true; 
} 
return false; 
} 
public double getCharge() { return 
labTest.getPrice(); 
} 
@Override 
public String toString() { 
String sampleStatus = (sample != null) ? "Collected (ID: " + sample.getId() + ")" : "NotCollected"; 
String resultStatus = (result != null) ? "Recorded (" + result.getResultValue() + ")" :"Pending Result"; 
return String.format("%s (Cost: $%.2f) | Sample: %s | Result: %s", labTest.getName(), 
labTest.getPrice(), sampleStatus, resultStatus); 
} 
}