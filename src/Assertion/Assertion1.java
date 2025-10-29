package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;


public class Assertion1 {

	
	@Test
	public void Test1() {
		String Act="Sampada";
		String Exp="Akshay";
		Assert.assertEquals(Act, Exp);  // failed
	
	}
	@Test
	public void Test2() {
		
		Assert.assertEquals(false, false);  // pass
	}
	@Test
	public void Test3() {
	
		String Act="Sampada";
		String Exp="Akshay";
		Assert.assertNotEquals(Act, Exp);  // passed
		
	}
	@Test
	public void Test4() {
		boolean result=true;
		Assert.assertTrue(result); // passed
	
	}
	@Test
	public void Test5() {
		boolean result=true;
		Assert.assertFalse(result);  // failed

	}
	@Test
	public void Test6() {
		String Text="Sampada";
		Assert.assertNotNull(Text);  // passed
	
	}
	@Test
	public void Test7() {
		String Text=null;
		Assert.assertNotNull(Text);  // failed
	
	}
}
