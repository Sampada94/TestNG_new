package TestNG_Keyword;

import org.testng.annotations.Test;

public class Invocation_count {

	@Test(invocationCount=3)
	public void test1() {
		System.out.println("test 1 run");
	}
	@Test(invocationCount=5)
	public void Addition() {
		int A=20;
		int B=30;
		int sum=A+B;
		System.out.println(sum);
	}
}
