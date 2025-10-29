package TestNG_Keyword;

import org.testng.annotations.Test;

public class Timeout {

	@Test(timeOut=2000)
	
	public void test1() {
		for(;;)
			System.out.println("Sampada Akshay ");
	}

}
