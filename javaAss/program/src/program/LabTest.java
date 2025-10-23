package program;

public class LabTest {
	private static int idCounter = 1; 
	private final int id; // Made final for immutability private 
	final String name; 
	private final double price; 
	public LabTest(String name, double price) { 
	if (price < 0) throw new IllegalArgumentException("Price cannot be negative."); this.id = 
	idCounter++; 
	this.name = name; this.price = 
	price; 
	} 
	public int getId() { return id; } 
	public String getName() { return name; } 
	public double getPrice() { return price; } 
	@Override 
	public String toString() { 
	return "Test ID: " + id + ", Name: " + name + ", Price: $" + String.format("%.2f", price); 

}
}
