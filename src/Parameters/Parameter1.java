package Parameters;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter1 {

	@Parameters({"A","B"})
	@Test
	public void Sum(int A,int B) {
	    int  Sum=A+B;
		System.out.println(Sum);
	}
}
