package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;



public class Assertion2_disadvantage {

	@Test
	public void Test1() {
		
		Assert.assertTrue(true);

		System.out.println("Sampada");
		
		String act="sampada";
		String Exp="sampada";
		Assert.assertEquals(act,Exp);
		
		System.out.println("Akshay");
		
		Assert.assertNull(act);
		
		System.out.println("Tambe");
		
		Assert.assertFalse(false);

		System.out.println("SSSSSSSSSSSSSSSs");
		
		String result=null;
		Assert.assertNull(result);
		
		
	}
}
