package org.jsp;

public class Laptop {
	private int id;
	private String brandName;
	private double cost;
	private int ram;
	private int rom;
	public Laptop(int id, String brandName, double cost, int ram, int rom) {
		super();
		this.id = id;
		this.brandName = brandName;
		this.cost = cost;
		this.ram = ram;
		this.rom = rom;
	}
	
	public Laptop() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Laptop [id=" + id + ", brandName=" + brandName + ", cost=" + cost + ", ram=" + ram + ", rom=" + rom
				+ "]";
	}
	
	

}
