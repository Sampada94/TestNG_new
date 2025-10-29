package Listeners;

import org.testng.annotations.Test;

import graphql.Assert;

public class Addmission {

	@Test(successPercentage=50,invocationCount=2)
	public void AddmissionLink() {
		System.out.println("Addmission broken Link");
	Assert.assertFalse(true);
	}
	@Test
	public void AddmissionResult() {
		System.out.println("Addmission Result");
		Assert.assertTrue(false);
	}
	
	
}
