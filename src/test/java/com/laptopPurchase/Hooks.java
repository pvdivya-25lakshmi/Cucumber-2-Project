package com.laptopPurchase;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void beforeMethod() {
		long Start = System.currentTimeMillis();
		System.out.println("Starting time" + Start);
	}
	
	@After
	public void afterMethod() {
		long end = System.currentTimeMillis();
		System.out.println("Ending Time" +end);
	}

}
