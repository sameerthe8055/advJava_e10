package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaptopDriver {
	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("yourx_e10.xml");
		
		Laptop laptop1 = (Laptop) applicationContext.getBean("l1");
		System.out.println(laptop1);
	}

}
