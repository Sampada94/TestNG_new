package Report_generation;

import static org.junit.Assert.assertFalse;

import org.testng.annotations.Test;

import graphql.Assert;

public class Addmission {

	@Test
	public void AddmissionLink() {
		System.out.println("Addmission Link");
		Assert.assertTrue(true);
	}
	@Test
	public void AddmissionResult() {
		System.out.println("Addmission Result");
		Assert.assertFalse(true);
	}
}
