package org.jsp;

public class Mobile {
	private int id;
	private String brandName;
	private double cost;
	private int rom;
	private int ram;
	
	private Battery battery;
	
	
	
	public Battery getBattery() {
		return battery;
	}
	public void setBattery(Battery battery) {
		this.battery = battery;
	}
	
	
	
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandName=" + brandName + ", cost=" + cost + ", rom=" + rom + ", ram=" + ram
				+ ", battery=" + battery + "]";
	}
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
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public int getRom() {
		return rom;
	}
	public void setRom(int rom) {
		this.rom = rom;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	
	

}
