package com.tiffin;

public class OrderService {

TaxCalculator calculator;	
int deliverycharge;
public OrderService(TaxCalculator calculator,int deliverycharge){
	this.deliverycharge = deliverycharge;
	this.calculator = calculator;
}
	public void generateBill(double itemTotal) {
		String servicename = "kitchen box";
		if(itemTotal >0) {
			System.out.println("Bill for your order toatl " + (itemTotal + calculator.calculateTax(itemTotal))+" by service" + servicename);
			System.out.println("with delivery charges it is " + (deliverycharge +(itemTotal + calculator.calculateTax(itemTotal))));
		}else {
			System.out.println("Invalid order");
		}
	}
}
