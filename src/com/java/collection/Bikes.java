package com.java.collection;
/**
* Laptop entity class Implements Comparable to define a natural/default sorting
* order. Comparable is useful when one sorting logic is the "most common" (here
* we consider price as the natural order).
*/
public class Bikes implements Comparable<Bikes> {
	private int id;
	private String brand;
	private int Milage;
	private double price;
 
	public Bikes(int id, String brand, int Milage, double price) {
		this.id = id;
		this.brand = brand;
		this.Milage = Milage;
		this.price = price;
	}
 
	public int getId() {
		return id;
	}
 
	public String getBrand() {
		return brand;
	}
 
	public int getMilage() {
		return Milage;
	}
 
	public double getPrice() {
		return price;
	}
 
	/**
	 * Comparable interface: natural order based on price Reason: Price is the most
	 * common field used when customers compare laptops.
	 */
 
	@Override
	public int compareTo(Bikes other) {
		return Double.compare(this.price, other.price);
	}
 
	@Override
	public String toString() {
		return "Bikes{" + "id=" + id + ", brand='" + brand + '\'' + ", milage=" + Milage + ", price=" + price + '}';
	}
}