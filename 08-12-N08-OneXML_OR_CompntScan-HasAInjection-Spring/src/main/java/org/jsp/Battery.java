package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Battery {
	private int id;
	private String brandName;
	private double capacity;
	
	
	public Battery(@Value("121") int id,@Value("Samsung Battery") String brandName,@Value("7000") double capacity) {
		super();
		this.id = id;
		this.brandName = brandName;
		this.capacity = capacity;
	}


	@Override
	public String toString() {
		return "Battery [id=" + id + ", brandName=" + brandName + ", capacity=" + capacity + "]";
	}
	
	
	
	
	

}
