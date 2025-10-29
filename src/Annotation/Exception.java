package Annotation;

import org.testng.annotations.Test;

public class Exception {

	@Test(expectedExceptions=Exception.class)
	public void Test1() {
		int no=10/0;
		
	}
}
