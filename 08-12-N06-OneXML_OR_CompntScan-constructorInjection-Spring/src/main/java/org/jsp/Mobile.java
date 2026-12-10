package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Mobile {
	
	private int id;
	private String brandName;
	private double cost;
	private int ram;
	private int rom;
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandName=" + brandName + ", cost=" + cost + ", ram=" + ram + ", rom=" + rom
				+ "]";
	}
	public Mobile(@Value("101")  int id,@Value("Vivo T4x") String brandName,@Value("14000") double cost,@Value("6") int ram,@Value("128") int rom) {
		super();
		this.id = id;
		this.brandName = brandName;
		this.cost = cost;
		this.ram = ram;
		this.rom = rom;
	}
	
	
	

}
