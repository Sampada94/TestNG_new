package TestNg_groups;

import org.testng.annotations.Test;

public class Addmission {

	@Test(groups="Link")
	public void AddmissionLink() {
		System.out.println("Addmission Link");
	}
	@Test(groups="Result")
	public void AddmissionResult() {
		System.out.println("Addmission Result");
	}
}
