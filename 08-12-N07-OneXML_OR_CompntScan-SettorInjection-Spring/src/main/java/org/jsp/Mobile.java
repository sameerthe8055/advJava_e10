package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
	
	// M1. direct specifying before variables
//	@Value("101")
//	private int id;
//	@Value("Vivo")
//	private String brandName;
//	@Value("14000")
//	private double cost;
//	
	
	// M2. addig in setters
	private int id;
	private String brandName;
	private double cost;
	public int getId() {
		return id;
	}
	@Value("101")
	public void setId(int id) {
		this.id = id;
	}
	public String getBrandName() {
		return brandName;
	}
	@Value("Vivo T4x")
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public double getCost() {
		return cost;
	}
	@Value("14000")
	public void setCost(double cost) {
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandName=" + brandName + ", cost=" + cost + "]";
	}
	
	
	
	

}
