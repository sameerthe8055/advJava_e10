package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MobileDriver {
	public static void main(String[] args) {
		ApplicationContext applicationContext = 
				new ClassPathXmlApplicationContext("yourx_e10.xml");
		
		// getBean has 2 overloaded methods
		// 1. (Object) getBean(String id): fetching Singleton class using id
		Mobile mobile1 = (Mobile) applicationContext.getBean("m1");
		System.out.println(mobile1); 
		// Mobile [id=101, brandName=voko, cost=15000.25, rom=0, ram=0]
		
		
		// 2. (Mobile) getBean(Mobile.class): fetching Singleton class using class
		Mobile mobile2 = applicationContext.getBean(Mobile.class);
				System.out.println(mobile2); 
		// Mobile [id=101, brandName=voko, cost=15000.25, rom=0, ram=0]
		
		
	}

}
