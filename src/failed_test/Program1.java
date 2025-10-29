package failed_test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program1 {

	@Test
	public void Test1() {
		System.out.println("Start");
		Assert.assertEquals("Java","TestNG");   // failed
	}

	@Test
	public void Test2() {
		System.out.println("Verify");
		Assert.assertEquals("Java","Java");   // passed
	}

	@Test
	public void Test3() {
		System.out.println("Start");
		Assert.assertNull(null);  // passed
		
	}
}
