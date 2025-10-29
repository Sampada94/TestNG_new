package Listeners;

import static org.testng.Assert.expectThrows;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class faculty {

	@Test
	public void facultyLink() {
		System.out.println("faculty Link");
		throw new SkipException("msg");
		
	}
	@Test
	public void FacultyResult() {
		System.out.println("Faculty Result");
	}
}
