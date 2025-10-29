package TestNG_Keyword;

import org.testng.annotations.Test;

public class Enable {
@Test
	public void A() {
		System.out.println("test case A");
	}
@Test
	public void D() {
		System.out.println("test case D");
	}
	@Test(enabled=false)
	public void F() {
		System.out.println("test case F");
	}
	@Test(enabled=false)
	public void X() {
		System.out.println("test case X");
	}
	@Test
	public void S() {
		System.out.println("test case S");
	}
	
}
