package Parameters;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter2 {

	@Parameters({"A","B"})
	@Test
	public void Sub(int A,int B) {
		int Sub=A-B;
		System.out.println(Sub);
	}
}
