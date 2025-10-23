package program;
public class Invoice { 
private static int idCounter = 1; 
private final int id; // Made final for immutability private 
final TestOrder order; // Association 
private final double taxRate = 0.10; // Example tax rate (10%) private 
final double subTotal; 
private final double taxAmount; 
private final double totalAmount; 
private String paymentStatus; 
public Invoice(TestOrder order) { 
this.id = idCounter++; 
this.order = order; 
this.paymentStatus = "PENDING"; this.subTotal = 
order.getTotalCost(); this.taxAmount = 
this.subTotal * taxRate; 
this.totalAmount = this.subTotal + this.taxAmount; 
} 
public int getId() { return id; } 
public TestOrder getOrder() { return order; } 
public String getPaymentStatus() { return paymentStatus; } public 
double getTotalAmount() { return totalAmount; } public void 
recordPayment(double amount) { 
if (this.paymentStatus.equals("PAID")) { 
throw new IllegalStateException("Invoice is already paid."); 
} 
if (amount >= this.totalAmount) { 
this.paymentStatus = "PAID"; 
if (order.areAllResultsRecorded()) { 
order.updateStatus("Complete - Paid"); 
} else { 
order.updateStatus("Invoiced - Paid (Results Pending)"); 
} 
System.out.printf(" Payment successful. Change/Overpayment: $%.2f\n", amount - this.totalAmount); 
} else { 
throw new IllegalArgumentException(String.format("Payment amount $%.2f is less than total $%.2f. Full payment required.", amount, totalAmount)); 
} 
}
@Override 
public String toString() { 
return String.format( "--- Invoice ID: %d ---\n" + "Order ID:%d | Patient: %s\n" + "Subtotal: $%.2f\n" + "Tax (%.0f%%): $%.2f\n" + "Total Due: $%.2f\n" + "Payment Status: %s", 
id, order.getId(), order.getPatient().getName(), 
subTotal, taxRate * 100, taxAmount, totalAmount, paymentStatus 
); 
} 
} 