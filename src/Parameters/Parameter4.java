package Parameters;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter4 {

	@Parameters({"A","B"})
	@Test
	public void Mul(int A,int B) {
	    int  Mul=A*B;
		System.out.println(Mul);
	}
}
