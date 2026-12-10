package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
	private int id;
	private String brandName;
	private double cost;
	
	private Battery battery;

	public Mobile(@Value("101") int id,@Value("Vivo T4x") String brandName,@Value("14000") double cost,@Autowired Battery battery) {
		super();
		this.id = id;
		this.brandName = brandName;
		this.cost = cost;
		this.battery = battery;
	}

	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandName=" + brandName + ", cost=" + cost + ", battery=" + battery + "]";
	}
	
	
	
	
	
	

}
