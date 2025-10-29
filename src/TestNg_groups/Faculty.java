package TestNg_groups;

import org.testng.annotations.Test;

public class Faculty {

	@Test(groups="Link")
	public void FacultyLink() {
		System.out.println("faculty Link");
	}
	@Test(groups="Result")
	public void FacultyResult() {
		System.out.println("Faculty Result");
	}
}
