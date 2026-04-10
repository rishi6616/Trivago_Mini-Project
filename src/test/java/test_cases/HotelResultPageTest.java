package test_cases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HotelResultPage;

public class HotelResultPageTest extends BaseTest {
	
	@Test(priority = 2,dependsOnMethods = {"testHomePage"})
	public void testHotelResults() throws InterruptedException {
		HotelResultPage p=new HotelResultPage(driver);
		p.setSortByUsingBestRating();
		p.displayHotelRates();
	}
	
}
