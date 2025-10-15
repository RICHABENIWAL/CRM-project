package TestNGExtraa;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNGextra {

	@Test(groups = "smoke")
	public void case1() {
		//System.out.println();
		Reporter.log("hey");

	}
	@Test(groups = "reg")
	public void case2() {
		Reporter.log("hey2");
	}
}
