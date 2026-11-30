package com.klef;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class StudentTest 
{
	private Student s;
	
	@BeforeAll
	static void beforeAll()
	{
		System.out.println("##### Testing started #####");
	}
	
	@BeforeEach
	public void setdata()
	{
		System.out.println("***** Before Each Test Case *****");
		s = new Student(1, "klu", "male", 55);
		//s  = null;
	}
	
	@Test
	public void testcase1()
	{
		assertNotNull(s);
	}
	
	@Test
	public void testcase2()
	{
		assertNull(s);
	}
	
	@Test
	public void testcase3()
	{
		assertEquals(1, s.getId());
	}
	
	@Test
	public void testcase4()
	{
		assertNotEquals(56, s.getMarks());
	}
	
	@Test
	public void testcase5()
	{
		assertEquals("klu", s.getName());
	}
	
	@Test
	public void testcase6()
	{
		Student s1 = new Student(2, "soa", "female", 38);
		assertTrue(s1.isPassed());
	}
	
	@Test
	public void testcase7()
	{
		assertFalse(s.isPassed());
	}
	
	@Test
	public void testcase8()
	{
		assertThrows(IllegalArgumentException.class,
				() -> s.setMarks(150)   );
	}

}
