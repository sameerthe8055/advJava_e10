package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MobileDriver {

	public static void main(String[] args) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("One.xml");
		
		Mobile mobile = applicationContext.getBean(Mobile.class);
		System.out.println(mobile);
	
	}
}
