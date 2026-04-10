package pages;

import java.time.LocalDate;

public class GenerateDates {
	
	public static String getCheckInDate() {
		return LocalDate.now().plusDays(1).toString();
	}
	
	public static String getCheckOutDate() {
		return LocalDate.now().plusDays(2).toString();
	}
}
