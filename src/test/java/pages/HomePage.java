package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage {
	WebDriver driver;
	WebDriverWait wait;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver,this);
	} 
	
	@FindBy(xpath ="//input[@id='input-auto-complete']")
	private WebElement searchBox;
	
	@FindBy(xpath = "//section[@class='udeIzO']//li[1]")
	private  WebElement firstSuggestion;
	
	@FindBy(xpath="//button[@data-testid='search-form-calendar']")
	private WebElement calendar;
	
	@FindBy(xpath = "//button[@data-testid='search-form-guest-selector']")
	private WebElement guestAndRooms;
	
	@FindBy(xpath = "//input[@data-testid='adults-amount']")
	private WebElement defaultAdults;
	
	@FindBy(xpath = "//input[@data-testid='rooms-amount']")
	private WebElement defaultRooms;
	
	@FindBy(xpath = "//button[normalize-space()='Apply']")
	private WebElement applyBtn;
	
	public void enterCity(String city) {
		wait.until(ExpectedConditions.visibilityOf(searchBox)).sendKeys(city);
		wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion)).click();
	}
	
//	public void selectDates(){
//		By checkIn=By.xpath("//time[@datetime='"+GenerateDates.getCheckInDate()+"']");
//		By checkOut=By.xpath("//time[@datetime='"+GenerateDates.getCheckOutDate()+"']");
//		calendar.click();
//		calendar.click();
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(checkIn))).click();
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(checkOut))).click();
//	}
	public void selectDates(){
		calendar.click();
		calendar.click();
		By checkIn=By.xpath("//button[contains(@data-testid,'valid-calendar-day')]/time[@datetime='"+GenerateDates.getCheckInDate()+"']");
		By checkOut=By.xpath("//button[contains(@data-testid,'valid-calendar-day')]/time[@datetime='"+GenerateDates.getCheckOutDate()+"']");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(checkIn))).click();
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(checkOut))).click();
	}
 
	public void selectGuestAndRooms(int adults,int rooms) {
		guestAndRooms.click();
		guestAndRooms.click();
		selectGuests(adults);
		selectRooms(rooms);
		
	
	}
	public void setApply() {
		wait.until(ExpectedConditions.visibilityOf(applyBtn)).click();
	}
	
	private void selectGuests(int adults) {
		String adultsPresent=defaultAdults.getAttribute("value");
		if(adults>Integer.parseInt(adultsPresent)) {
			int numOfTimes=adults-Integer.parseInt(adultsPresent);
			for(int i=0;i<numOfTimes;i++) {
				driver.findElement(By.xpath("//button[@data-testid='adults-amount-plus-button']")).click();
			}
		}
		else if(adults<Integer.parseInt(adultsPresent)) {
			int numOfTimes=Integer.parseInt(adultsPresent)-adults;
			for(int i=0;i<numOfTimes;i++) {
				driver.findElement(By.xpath("//button[@data-testid='adults-amount-minus-button']")).click();
			}

		}
	}
	
	private void selectRooms(int rooms) {
		String roomsPresent=defaultRooms.getAttribute("value");
		if(rooms>Integer.parseInt(roomsPresent)) {
			int numOfTimes=rooms-Integer.parseInt(roomsPresent);
			for(int i=0;i<numOfTimes;i++) {
				driver.findElement(By.xpath("//button[@data-testid='rooms-amount-plus-button']")).click();
			}
		}
		else if(rooms<Integer.parseInt(roomsPresent)) {
			int numOfTimes=Integer.parseInt(roomsPresent)-rooms;
			for(int i=0;i<numOfTimes;i++) {
				driver.findElement(By.xpath("//button[@data-testid='rooms-amount-minus-button']")).click();
			}

		}
	}}
	
