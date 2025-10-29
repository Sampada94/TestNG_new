package Assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 {

	@Test
	public void Test1() {
		SoftAssert soft=new SoftAssert();
		System.out.println("sampada");
		soft.assertEquals("java","TestNG");  //failed
		System.out.println("akshay");
		soft.assertNull(null);
		System.out.println("Automation");
		soft.assertAll();
	}
}
