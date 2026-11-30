package com.klef;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest 
{
	Calculator c = new Calculator();
	
	
	
	@Test
	public void testcase1()
	{
		int result = c.addition(3, -9);
		
		
		assertEquals(-6, result);
	}
	
	@Test
	public void testcase2()
	{
		int result = c.subtraction(6, 4);
		
		assertEquals(2, result);
	}
	
	@Test
	public void testcase3()
	{
		int result = c.multiplication(10, 5);
		
		assertEquals(50, result);
	}
	
	@Test
	public void testcase4()
	{
		int result = c.division(10, 2);
		
		assertEquals(5, result);
	}
	
	@Test
	public void testcase5()
	{
		assertThrows(IllegalArgumentException.class, 
				      () ->   c.division(2, 0) );
	}
	
	@Test
	public void testcase6()
	{
		assertThrows(IllegalArgumentException.class, 
			      () ->   c.division(2, 5) );
	}
}
