package NinzaCRMextra;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import NinzaCrmBase.BaseClass;

public class CreateContactTest extends BaseClass {
	
	public WebDriver driver;
	
	@Test 
	public void createCampaign() throws InterruptedException, EncryptedDocumentException, IOException{
		
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);

		FileInputStream fis1 = new FileInputStream(
				"C:\\Users\\DELL\\eclipse-workspace\\ninja.RM\\src\\test\\resources\\New Microsoft Excel NinjaData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		 
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();

		// Create Contact....Name of Organization
		String nameofOrg = wb.getSheet("Contact").getRow(1).getCell(0).getStringCellValue();
		WebElement organization = driver.findElement(By.name("organizationName"));
		organization.sendKeys(nameofOrg);
		Thread.sleep(2000);

		// Title
		String title = wb.getSheet("Contact").getRow(1).getCell(1).getStringCellValue();
		WebElement nTitle = driver.findElement(By.name("title"));
		nTitle.sendKeys(title);
		Thread.sleep(2000);

		// Contact Name
		String nameOfContact = wb.getSheet("Contact").getRow(1).getCell(2).getStringCellValue();
		WebElement nContact = driver.findElement(By.name("contactName"));
		nContact.sendKeys(nameOfContact);
		Thread.sleep(2000);

		// Mobile
		String mobile = wb.getSheet("Contact").getRow(1).getCell(3).getStringCellValue();
		WebElement nMobile = driver.findElement(By.name("mobile"));
		nMobile.sendKeys(mobile);
		Thread.sleep(2000);

		// Handle Campaign Selection...
		String pid = driver.getWindowHandle();

		driver.findElement(By.xpath("//div[@class='form-group']//div//button[@type='button']")).click();

		Set<String> IDs = driver.getWindowHandles();
		IDs.remove(pid);
		
		for (String i : IDs) {
			driver.switchTo().window(i);
			if (driver.getCurrentUrl().contains("Campaign")) {
				break;				
			}
		}
		
		WebElement camDD = driver.findElement(By.id("search-criteria"));
		
		Select selCam = new Select(camDD);
		selCam.selectByIndex(1);
		
		Thread.sleep(3000);
		

		String camId = wb.getSheet("Contact").getRow(1).getCell(4).getStringCellValue();
		WebElement camID = driver.findElement(By.xpath("//input[@id='search-input']"));
		camID.sendKeys(camId);
		Thread.sleep(2000);
		// driver.findElement(By.xpath("//input[@id='search-input']")).sendKeys("CAM00003");

		// Click Select
		driver.findElement(By.xpath("//tbody/tr[1]/td[7]")).click();
		Thread.sleep(2000);

		// Switch back to parent
		driver.switchTo().window(pid);

		// Save Contact
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);

		// Verify Success

		if (driver.getPageSource().contains("Successfully Added")) {
			System.out.println("Contact with Campaign Created Successfully");
		} else {
			System.out.println("Contact Creation Failed");
		}
		Thread.sleep(1000);
		driver.quit();
	}


}
