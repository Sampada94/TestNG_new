package TestNG_Keyword;

import org.testng.annotations.Test;

public class Depends_on_method {

	@Test
	public void Login() {
		System.out.println("Login ");
		int no=10/0;
	}
	@Test
	public void Homepage() {
		System.out.println("Homepage ");
	}
	@Test(dependsOnMethods="Login")
	public void Username() {
		System.out.println("Username ");
	}
	@Test
	public void password() {
		System.out.println("password ");
	}
}
