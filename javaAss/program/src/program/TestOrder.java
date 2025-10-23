package program;
import java.util.*; public class 
TestOrder { 
private static int idCounter = 1; 
private final int id; // Made final for immutability private 
final Patient patient; // Association 
private final List<TestOrderItem> orderItems; // Aggregation private 
String status; 
public TestOrder(Patient patient) { this.id = 
idCounter++; 
this.patient = patient; 
this.orderItems = new ArrayList<>(); 
this.status = "Created"; // Business Rule 1 start state 
} 
public int getId() { return id; } 
public Patient getPatient() { return patient; } 
public List<TestOrderItem> getOrderItems() { return orderItems; } 
public String getStatus() { return status; } 
public void addTest(LabTest test) { orderItems.add(new 
TestOrderItem(test)); 
} 
public double getTotalCost() { double sum 
= 0; 
for (TestOrderItem item : orderItems) { 
sum += item.getCharge(); // Use getCharge() from TestOrderItem 
} 
return sum; 
} 
public void updateStatus(String newStatus) { this.status 
= newStatus; 
} 
public boolean areAllSamplesCollected() { 
return orderItems.stream().allMatch(item -> item.getSample() != null); 
} 
public boolean areAllResultsRecorded() { 
return orderItems.stream().allMatch(item -> item.getResult() != null); 
} 
@Override 
public String toString() { 
StringBuilder sb = new StringBuilder(); sb.append("Order ID:").append(id).append(", Patient: ").append(patient.getName()).append(" (ID: ").append(patient.getId()).append(")\n"); sb.append("Order Status: ").append(status).append(", Total Cost: $").append(String.format("%.2f", getTotalCost())).append("\n"); sb.append("--- Tests --- (Items: ").append(orderItems.size()).append(")\n"); int 
index = 0; 
for (TestOrderItem item : orderItems) { sb.append(" [").append(index++).append("] ").append(item.toString()).append("\n"); 
} 
return sb.toString(); 
} 
}
