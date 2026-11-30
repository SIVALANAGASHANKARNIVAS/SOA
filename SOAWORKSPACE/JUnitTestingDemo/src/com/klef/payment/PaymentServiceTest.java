package com.klef.payment;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PaymentServiceTest 
{
	private PaymentService paymentService;
	
	@BeforeEach
	void setup()
	{
		System.out.println("***Before Each TestCase***");
		paymentService = new PaymentService();
	}
	
	
	//1. Valid Payment
	@Test
	public void testcase1()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Successful", result);
	}
	//
	@Test
	void testcase2()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",-500,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase3()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",0,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase4()
	{
		PaymentRequest request =
				new PaymentRequest(101,"","1234567890123456",5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase5()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","",5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase6()
	{
		
		String result = paymentService.processpayment(null);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase7()
	{
		PaymentRequest request =
				new PaymentRequest(101," ","1234567890123456",5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	@Test
	void testcase8()
	{
		PaymentRequest request =
				new PaymentRequest(101,null,"1234567890123456",5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	// 9.
	@Test
	void testcase9()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John",null,5000,"CARD","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	// 10. Missing Payment Method
	@Test
	void testcase10()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",5000,"","INR","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	//11. Missing Currency
	@Test
	void testcase11()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",5000,"CARD","","Online Course Payment");
		String result = paymentService.processpayment(request);
		
		assertEquals("Payment Failed", result);
		
	}
	//12. Direct Validation Test
	@Test
	void testcase12()
	{
		PaymentRequest request =
				new PaymentRequest(101,"John","1234567890123456",5000,"CARD","INR","Online Course Payment");
		boolean result = paymentService.validatePaymentDetails(request);
		
		assertTrue(result);
		
	}
	
	
	

	

}
