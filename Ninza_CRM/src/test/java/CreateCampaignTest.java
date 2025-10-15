
public class CreateCampaignTest {

	@Test
	public void createCampaignTest() throws IOException, InterruptedException {
		String cName = "kjhbvcdrtgvcfg";

		HomePage hp = new HomePage(driver);
		hp.getCamp().click();

		CampaignPage cp = new CampaignPage(driver);

		cp.getCreateCamp().click();
		cp.getCampName().sendKeys(cName);
		cp.getTargetSize().sendKeys("15");
		cp.getCreateCampButton().click();

//		Verification
		String actcName = driver.findElement(By.xpath("//td[text()='" + cName + "']")).getText();
		Assert.assertEquals(actcName, cName);
	}

}
