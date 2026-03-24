package generic_utility;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaUtility {

	public static int generateRanNum() {
		int random = (int) (Math.random() * 9999);
		return random;
	}

	static String getCurrentsDateAndTime() {
		LocalDateTime currentTime = LocalDateTime.now();
		DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		return currentTime.format(format1);
		
//		17022026_151130
//		return null;
	}

	public static void main(String[] args) {
		String orgName = "qspiders_" + generateRanNum();
		System.out.println(orgName);
		
		String crntTime = JavaUtility.getCurrentsDateAndTime();
		System.out.println(crntTime);
	}

	
	
}
