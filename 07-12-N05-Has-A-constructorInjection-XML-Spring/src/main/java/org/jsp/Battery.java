package org.jsp;

public class Battery {
	private int id;
	private String brandName;
	private double capacity;
	@Override
	public String toString() {
		return "Battery [id=" + id + ", brandName=" + brandName + ", capacity=" + capacity + "]";
	}
	public Battery(int id, String brandName, double capacity) {
		super();
		this.id = id;
		this.brandName = brandName;
		this.capacity = capacity;
	}
	
	
	
	
	
}
