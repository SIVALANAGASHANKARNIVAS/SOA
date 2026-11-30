package com.klef;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

public class StringUtilTest 
{
	StringUtil util = new StringUtil();
	
	@Test
	public void testcase1()
	{
		String output = util.stringreverse("paradise");
		
	    assertEquals("esidarap", output);
	}
	
	@Test
	public void testcase2()
	{
		String output = util.stringlowercase("ParadisE");
		
		assertEquals("paradise", output);
	}

	@Test
	public void testcase3()
	{
		boolean output = util.isEmpty(null);
		
		assertTrue(output);
	}
	
	@Test
	public void testcase4()
	{
		boolean output = util.isEmpty("shit");
		
		assertTrue(output);	
	}
	
	@Test
	public void testcase5()
	{
		String output = util.stringuppercase("fSAd");
		
		assertEquals("FSAD", output);
	}
	
	@Test
	public void testcase6()
	{
		int len = util.stringlength("kluniversity");
		assertEquals(12, len);
	}
	
	@Test
	public void testcase7()
	{
		String output = util.stringreverse("soa");
		
		assertNotEquals("soa", output);
	}
	
	@Test
	public void testcase8()
	{
		boolean output = util.isEmpty("klu");
		
		assertFalse(output);
	}
	
	@Test
	public void testcase9()
	{
		String output = util.stringlowercase("jadal");
		
		assertNotNull(output);
	}
	
	@Test
	public void testcase10()
	{
		int len = util.stringlength("fsad");
		
		assertNotEquals(4, len);
	}
	
}
