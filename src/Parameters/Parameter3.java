package Parameters;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter3 {

	@Parameters({"A","B"})
	@Test
	public void Div(int A,int B) {
		int Sub=A/B;
		System.out.println(Sub);
	}
}
