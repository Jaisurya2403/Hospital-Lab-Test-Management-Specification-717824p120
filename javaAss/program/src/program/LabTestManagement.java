package program;
import java.util.*; 
public class LabTestManagement { 
private static final Map<Integer, Patient> patients = new HashMap<>(); 
private static final Map<Integer, LabTest> labTests = new HashMap<>(); 
private static final Map<Integer, TestOrder> orders = new HashMap<>(); 
private static final Map<Integer, Invoice> invoices = new HashMap<>(); 
private static final Scanner scanner = new Scanner(System.in); 
public static void main(String[] args) { 
setupInitialData(); 
boolean running = true; while 
(running) { displayMenu(); 
String choice = scanner.nextLine().trim(); try { 
switch (choice) { 
case "1": addPatient(); break; 
case "2": addLabTest(); break; // <-- This method call is now correctly defined below 
case "3": createTestOrder(); break; case 
"4": collectSample(); break; case "5": 
recordResult(); break; case "6": 
generateInvoice(); break; case "7": 
recordPayment(); break; case "8": 
displayOrders(); break; 
case "9": running = false; System.out.println("Exiting System. Goodbye! "); 
break; 
default: System.out.println(" Invalid choice . Please select an option between 1 and 9."); 
} 
} catch (InputMismatchException | NumberFormatException e) { 
System.err.println("\n Input Error: Please enter a valid number or correct input format."); 
} catch (IllegalArgumentException | IllegalStateException e) { System.err.println("\n Operation Failed: " + e.getMessage() + "\n"); 
} catch (Exception e) { 
System.err.println("\n General Error: An unexpected error occurred. " + e.getMessage() + 
"\n"); 
} 
} 
} 
private static void setupInitialData() { 
patients.put(1, new Patient("Alice Johnson", 30, "Female")); 
patients.put(2, new Patient("Bob Smith", 45, "Male")); 
labTests.put(1, new LabTest("CBC", 15.00)); labTests.put(2, new 
LabTest("Lipid Panel", 45.50)); labTests.put(3, new 
LabTest("TSH", 60.00)); 
} 
private static void displayMenu() { 
System.out.println("\n======="); 
System.out.println(" Hospital Lab Test Management System "); 
System.out.println("========"); 
System.out.println("1. Add Patient"); 
System.out.println("2. Add Lab Test"); 
System.out.println("3. Create Test Order"); 
System.out.println("4. Collect Sample"); 
System.out.println("5. Record Result"); 
System.out.println("6. Generate Invoic"); 
System.out.println("7. Record Payment"); 
System.out.println("8. Display Orders"); 
System.out.println("9. Exit"); System.out.print("Enter your choice: "); 
} 
private static void addPatient() { 
System.out.print("Enter Patient Name: "); 
String name = scanner.nextLine().trim(); 
if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty."); 
System.out.print("Enter Age: "); 
int age = Integer.parseInt(scanner.nextLine()); 
if (age <= 0 || age > 120) throw new IllegalArgumentException("Invalid age entered."); 
System.out.print("Enter Gender (M/F/O): "); 
String gender = scanner.nextLine().trim();
Patient p = new Patient(name, age, gender); 
patients.put(p.getId(), p); System.out.println("Patient added"+p); 
} 
private static void addLabTest() { 
System.out.print("Enter Test Name: "); String 
name = scanner.nextLine().trim(); 
if (name.isEmpty()) throw new IllegalArgumentException("Test name cannot be empty."); 
System.out.print("Enter Price: $"); 
double price = Double.parseDouble(scanner.nextLine()); 
LabTest test = new LabTest(name, price); 
labTests.put(test.getId(), test); System.out.println(" Lab Test added: " + test); 
} 
private static void createTestOrder() { if 
(patients.isEmpty()) { 
System.out.println(" Please add a patient first."); return; 
} 
System.out.println("\n--- Available Patients ---"); patients.values().forEach(p -> 
System.out.println("ID " + p.getId() + ": " + p.getName())); 
System.out.print("Enter Patient ID for the order: "); int 
patientId = Integer.parseInt(scanner.nextLine()); 
Patient p = patients.get(patientId); 
if (p == null) throw new IllegalArgumentException("Patient ID " + patientId + " not found."); 
TestOrder order = new TestOrder(p); 
System.out.println("\n--- Available Tests ---"); 
labTests.values().forEach(t -> System.out.println("ID " + t.getId() + ": " + t.getName() + " ($" + String.format("%.2f", t.getPrice()) + ")")); 
boolean adding = true; 
while(adding) { 
System.out.print("Enter Test ID to add (or 'D' when done): "); String 
input = scanner.nextLine().trim(); 
if (input.equalsIgnoreCase("D")) { adding = 
false; 
} else { 
int testId = Integer.parseInt(input); 
LabTest test = labTests.get(testId); if 
(test != null) { order.addTest(test); 
System.out.println("Test added: " + test.getName()); 
} else { 
System.out.println(" Test ID " + testId + " not found. Try again."); 
} 
} 
} 
if (order.getOrderItems().isEmpty()) { System.out.println("Order cancelled as no tests were added."); return; 
} 
orders.put(order.getId(), order); 
System.out.println("Test Order created: ID " + order.getId() + " for " + p.getName() + "."); 
System.out.println("Total Cost: $" + String.format("%.2f", order.getTotalCost())); 
} 
private static void collectSample() { System.out.print("Enter Order ID for sample collection: "); 
int orderId = Integer.parseInt(scanner.nextLine()); TestOrder order = 
orders.get(orderId); 
if (order == null) throw new IllegalArgumentException("Order ID " + orderId + " not found."); 
System.out.println("--- Tests in Order " + orderId + " requiring samples ---"); 
List<TestOrderItem> pendingItems = new ArrayList<>(); 
int index = 0; 
for (TestOrderItem item : order.getOrderItems()) { if 
(item.getSample() == null) { 
System.out.println(index + ". " + item.getLabTest().getName() + " (Status: Pending Sample)"); 
pendingItems.add(item); 
} 
index++; 
} 
if (pendingItems.isEmpty()) { 
System.out.println("No pending samples for this order. Status: " + 
order.getStatus()); 
return; 
} 
System.out.print("Enter the index number of the test to sample: "); int 
itemIndex = Integer.parseInt(scanner.nextLine()); 
if (itemIndex < 0 || itemIndex >= pendingItems.size()) { 
throw new IllegalArgumentException("Invalid index selected."); 
} 
TestOrderItem item = pendingItems.get(itemIndex); Sample 
sample = new Sample(); item.addSample(sample); 
if (order.areAllSamplesCollected()) { 
order.updateStatus("All Samples Collected"); 
} else { 
order.updateStatus("Partially Sampled"); 
} 
System.out.println(" Sample collected (ID " + sample.getId() + ") and linked to " + 
item.getLabTest().getName()); 
} 
private static void recordResult() { System.out.print("Enter Order ID for result recording: "); 
int orderId = Integer.parseInt(scanner.nextLine()); TestOrder order = orders.get(orderId); 
if (order == null) throw new IllegalArgumentException("Order ID " + orderId + " not found."); 
System.out.println("--- Samples in Order " + orderId + " pending results ---"); 
List<TestOrderItem> sampledItems = new ArrayList<>(); 
int index = 0; 
for (TestOrderItem item : order.getOrderItems()) { 
if (item.getSample() != null && item.getResult() == null) { 
System.out.println(index + ". " + item.getLabTest().getName() + " (Sample ID: " 
+ item.getSample().getId() + ")"); 
sampledItems.add(item); 
} 
index++; 
} 
if (sampledItems.isEmpty()) { 
System.out.println("No collected samples pending results for this order."); return; 
} 
System.out.print("Enter the index number of the test to record result for: "); int 
itemIndex = Integer.parseInt(scanner.nextLine()); 
if (itemIndex < 0 || itemIndex >= sampledItems.size()) { 
throw new IllegalArgumentException("Invalid index selected."); 
} 
TestOrderItem item = sampledItems.get(itemIndex); System.out.print("Enter Result Value (e.g., 'Positive', '150 mg/dL'): "); String resultValue = 
scanner.nextLine().trim(); 
TestResult result = new TestResult(resultValue); if 
(item.addResult(result)) { 
System.out.println(" Result recorded: " + result.getResultValue() + " for " + item.getLabTest().getName()); 
if (order.areAllResultsRecorded()) { 
order.updateStatus("Resulted"); 
} 
} else { 
System.out.println(" Error: Sample not collected or result already recorded."); 
} 
} 
private static void generateInvoice() { System.out.print("Enter Order ID to generate invoice for: "); 
int orderId = Integer.parseInt(scanner.nextLine()); TestOrder order = orders.get(orderId); 
if (order == null) throw new IllegalArgumentException("Order ID " + orderId + " not found.");
if (invoices.values().stream().anyMatch(inv -> inv.getOrder().getId() == orderId)) 
{ 
System.out.println(" Invoic already exists for Order ID " + orderId + "."); return; 
} 
Invoice invoice = new Invoice(order); // Uses 'invoic' 
invoices.put(invoice.getId(), invoice); 
order.updateStatus("Invoiced - Pending Payment"); 
System.out.println(" Invoic generated:"); 
System.out.println(invoice); 
} 
private static void recordPayment() { 
System.out.print("Enter Invoic ID for payment: "); int 
invoiceId = Integer.parseInt(scanner.nextLine()); 
Invoice invoice = invoices.get(invoiceId); // Uses 'invoic' 
if (invoice == null) throw new IllegalArgumentException("Invoic ID " + invoiceId 
+ " not found."); 
if (invoice.getPaymentStatus().equals("PAID")) { 
System.out.println("Invoic is already PAID."); return; 
} 
System.out.print("Invoic total is $" + String.format("%.2f", 
invoice.getTotalAmount()) + ". Enter payment amount: $"); 
double amount = Double.parseDouble(scanner.nextLine()); 
invoice.recordPayment(amount); 
} 
private static void displayOrders() {
if (orders.isEmpty()) { 
System.out.println("No orders have been placed yet."); return; 
} 
System.out.println("\n==== ORDER SUMMARY ======"); for 
(TestOrder order : orders.values()) { System.out.println(order); 
System.out.println("--------------------- "); 
} 
System.out.println("\n===== INVOIC STATUS ======"); if 
(invoices.isEmpty()) { 
System.out.println("No invoices generated yet."); 
} else { 
for (Invoice invoice : invoices.values()) { // Uses 'invoic' 
System.out.println(invoice.getId() + " | Order " + invoice.getOrder().getId() + " | Patient: " + invoice.getOrder().getPatient().getName() + 
" | Total: $" + String.format("%.2f", invoice.getTotalAmount()) + " | Status: " + invoice.getPaymentStatus()); 
} 
} 
System.out.println("======"); 
} 
} 
