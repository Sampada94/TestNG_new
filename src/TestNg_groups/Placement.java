package TestNg_groups;

import org.testng.annotations.Test;

public class Placement {

	@Test(groups="Link")
	public void PlacementLink() {
		System.out.println("Placement Link");
	}
	@Test(groups="Result")
	public void PlacementResult() {
		System.out.println("Placement Result");
	}
}
