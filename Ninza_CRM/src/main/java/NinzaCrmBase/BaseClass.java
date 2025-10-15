package NinzaCrmBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	public WebDriver driver;
	
	@BeforeClass
	public void openBro() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/NinjaCD.properties");
		Properties pobj = new Properties();
		pobj.load(fis);

		System.setProperty("webdriver.edge.driver", "D:\\edgedriver_win64 (1)\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();

	}
	
	@BeforeMethod
	public void logIn() throws InterruptedException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/NinjaCD.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("un");
		String PASSWORD = pobj.getProperty("pwd");

		WebElement un = driver.findElement(By.id("username"));
		un.click();
		un.sendKeys(USERNAME);
		Thread.sleep(2000);

		WebElement pw = driver.findElement(By.id("inputPassword"));
		pw.click();
		pw.sendKeys(PASSWORD);
	}
	
	@AfterMethod
	public void logOut() {
		
	}
	
	@AfterClass
	public void closeBrowser() {
		
	}
	
	
}
