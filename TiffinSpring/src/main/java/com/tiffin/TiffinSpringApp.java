package com.tiffin;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TiffinSpringApp {
public static void main(String[] args) {
ApplicationContext context = new ClassPathXmlApplicationContext("beans-festival.xml");

OrderService service = context.getBean("orderService", OrderService.class);
service.generateBill(130);
}
}
