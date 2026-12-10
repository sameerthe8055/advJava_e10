package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaptopDriver {
	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("yourx.xml");
		
		Battery battery1 = applicationContext.getBean(Battery.class);
		System.out.println(battery1);
		
		Laptop laptop1 = (Laptop) applicationContext.getBean("l1");
		System.out.println(laptop1);
	}

}
