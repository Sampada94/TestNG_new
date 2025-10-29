package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {

	// Soft assert do verification if any verification is failed ,notify and executed the rest of verification in test method
	
    @Test
	public void Test1() {
	
	SoftAssert soft=new SoftAssert();	
	
	System.out.println("Start1");
		soft.assertTrue(true);
		System.out.println("Sampada");
		soft.assertEquals("java", "java");
		System.out.println("Stop1");
		soft.assertAll();
		
	}

	@Test
	
	public void Test2() {
		
		SoftAssert soft=new SoftAssert();
		
		System.out.println("Start2");
		soft.assertTrue(true);
		System.out.println("Welcom");
		soft.assertEquals("java", "Python");
		System.out.println("Stop2");
		soft.assertAll();
	}
}
