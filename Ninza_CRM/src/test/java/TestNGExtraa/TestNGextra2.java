package TestNGExtraa;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNGextra2 {

	@Test
	public void case1() {
		//System.out.println();
		Reporter.log("hey");

	}
	@Test
	public void case2() {
		Reporter.log("hey2");
	}
}
