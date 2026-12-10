package org.jsp;

public class Battery {
	private int id;
	private String brandName;
	private double capacity;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public double getCapacity() {
		return capacity;
	}
	public void setCapacity(double capacity) {
		this.capacity = capacity;
	}
	@Override
	public String toString() {
		return "Battery [id=" + id + ", brandName=" + brandName + ", capacity=" + capacity + "]";
	}
	
	
	

}
