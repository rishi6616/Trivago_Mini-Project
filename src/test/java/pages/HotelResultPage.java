package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelResultPage {
	WebDriver driver;
	WebDriverWait wait;
	
	public HotelResultPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver,this);
	}
	
	// Sort by dropdown button
	@FindBy(xpath = "//button[.//span[text()='Sort by']]")
	WebElement sortByBtn;

	@FindBy(xpath = "//li[@class='dRgPKC'][2]")
	WebElement ratingAndRecommendedOption;

	// Apply button inside sort popover
	@FindBy(xpath = "//button[.//span[text()='Apply']]")
	WebElement applySortBtn;
	
	public void setSortByUsingBestRating() throws InterruptedException {

	    // Click Sort by dropdown
	    wait.until(ExpectedConditions.elementToBeClickable(sortByBtn)).click();


	    // Select "Rating & Recommended"
	    wait.until(ExpectedConditions.elementToBeClickable(ratingAndRecommendedOption)).click();

	    // Click Apply
	    wait.until(ExpectedConditions.elementToBeClickable(applySortBtn)).click();
	}

	
	public void displayHotelRates() {

		// Locate all rating elements
		List<WebElement> ratingElements =
		        driver.findElements(By.xpath("//span[@itemprop='ratingValue']"));

		// Store ratings in a list
		List<Double> ratings = new ArrayList<>();

		for (WebElement element : ratingElements) {
		    ratings.add(Double.parseDouble(element.getText()));
		}

		// Check if ratings are in descending order
		boolean isDescending = true;

		for (int i = 0; i < ratings.size() - 1; i++) {
		    if (ratings.get(i) < ratings.get(i + 1)) {
		        isDescending = false;
		        break;
		    }
		}

		// Output result
		System.out.println("Ratings list: " + ratings);
		System.out.println("Descending order check: " + isDescending);
		
		
	}
}
