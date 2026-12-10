package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MobileDriver {
	public static void main(String[] args) {
		ApplicationContext applicationContext = 
				new ClassPathXmlApplicationContext("yourx.xml");
		
		Mobile mobile1 = applicationContext.getBean(Mobile.class);
		System.out.println(mobile1);
		
		
		Battery battery1 =   applicationContext.getBean(Battery.class);
		System.out.println(battery1);
	}

}
