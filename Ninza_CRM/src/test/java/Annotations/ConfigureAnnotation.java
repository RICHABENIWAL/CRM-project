package Annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigureAnnotation {
	
	@BeforeSuite
	public void beSu() {
		System.out.println("db connection + report genration");
		
	}
	
	@BeforeTest
	public void beTe() {
		System.out.println("preconditions");
	}
	
	@BeforeClass
	public void beCl() {
		System.out.println("");
	}
	
	@BeforeMethod()
		public void beMe() {
			System.out.println("login");
		}
	
	@Test
	public void testCase1() {
		System.out.println();
	}
	
	@AfterMethod()
	public void afMe() {
		System.out.println("logout");
	}
	
	
	@AfterClass
	public void afCl() {
		System.out.println("");
	}
	
	@AfterTest
	public void afTe() {
		System.out.println("postconditions");
	}
	
	@AfterSuite
	public void afSu() {
		System.out.println("db connection retrive + repot genration + backup");
		
	}
	

}
