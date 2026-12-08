package com.tiffin;

public class GstTaxCalculator implements TaxCalculator {

	@Override
	public double calculateTax(double itemtotal) {
		return itemtotal * 0.05;

	}

	
	

	
}
