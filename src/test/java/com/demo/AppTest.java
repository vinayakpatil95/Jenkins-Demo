package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest{
	@Test
	void testAddition(){
		App app=new App();
		assertEquals(10,app.add(5,5));
	}

	@Test
	void testMultiplication(){
		App app=new App();
		assertEquals(50,app.multiply(5,10));
	}
}
