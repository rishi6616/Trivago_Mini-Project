package test_cases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import utilities.ConfigReader;

public class HomePageTest extends BaseTest {
	
	@Test(priority = 1)
	public void testHomePage() throws Exception {
			HomePage h=new HomePage(driver);
			ConfigReader readData=new ConfigReader();
			String city=readData.getCity();
			int adultCount=readData.getAdultsCount();
			int roomCount=readData.getRoomCount();
			h.enterCity(city);
			h.selectDates();
			h.selectGuestAndRooms(adultCount,roomCount);
			h.setApply();
	}
	
}
