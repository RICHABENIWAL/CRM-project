import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Compaign2 {
public static void main(String[] args) throws IOException, InterruptedException {
		
		System.setProperty("webdriver.edge.driver", "D:\\edgedriver_win64 (1)\\msedgedriver.exe");
				
				
				FileInputStream fis = new FileInputStream("./src/test/resources/commonData.properties");
				
				Properties pObj = new Properties();
				pObj.load(fis);
				
				String BROWSER = pObj.getProperty("bro");
				String URL = pObj.getProperty("url");
				String USERNAME = pObj.getProperty("un");	
				String PASSWORD = pObj.getProperty("pwd");
				
				WebDriver driver = null;
				
				if (BROWSER.equalsIgnoreCase("chrome")) {
					driver = new EdgeDriver();
				} else if (BROWSER.equalsIgnoreCase("edge")){
					driver = new EdgeDriver();
				}else {
					driver = new EdgeDriver();
				}
				
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				
				driver.get(URL);
				
//				login
				driver.findElement(By.id("username")).sendKeys(USERNAME);
				driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
				driver.findElement(By.xpath("//button[text()='Sign In']")).click();
				
				
//				Create campaign
				driver.findElement(By.linkText("Campaigns")).click();
				
				driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
					
		//create workbookfactory
				
				FileInputStream com = new FileInputStream("./src/test/resources/c.xlsx");
				Workbook wb = WorkbookFactory.create(com);
				
				
				String cName = wb.getSheet("Sheet1").getRow(2).getCell(1).getStringCellValue();
				//compaign name
				driver.findElement(By.name("campaignName")).sendKeys(cName);
				
				
				String date= "15-10-2025";//wb.getSheet("Sheet1").getRow(2).getCell(4).getStringCellValue();
				driver.findElement(By.name("expectedCloseDate")).sendKeys(date);
				
				
				
				//target audience
						driver.findElement(By.name("targetAudience")).sendKeys(wb.getSheet("Sheet1").getRow(2).getCell(5).getStringCellValue());
					//compaign status	
						driver.findElement(By.name("campaignStatus")).sendKeys(wb.getSheet("Sheet1").getRow(2).getCell(2).getStringCellValue());
					//description	
						driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(wb.getSheet("Sheet1").getRow(2).getCell(6).getStringCellValue());
						
				//target size
						
						double ts =wb.getSheet("Sheet1").getRow(2).getCell(3).getNumericCellValue();
						int target =(int)ts;
						driver.findElement(By.name("targetSize")).sendKeys(target+"");
				
				
				
				
				driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
				
//				Verification
				String actcName = driver.findElement(By.xpath("//td[text()='"+cName+"']")).getText();
				if (actcName.equals(cName)) {
					System.out.println("Campaign Created Successfully!!!");
				}
				
				
				Thread.sleep(2000);
				driver.quit();

	}

}
