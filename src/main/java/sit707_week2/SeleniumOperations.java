package sit707_week2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
// import org.apache.commons.io.FileUtils;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * @author Ahsan Habib
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void demoblaze_registration_page(String url) {

    System.setProperty("webdriver.chrome.driver",
            "/Users/ayushindapure/Desktop/TRIMESTER 3 - ASSIGNMENTS/SOFTWARE TESTING - SIT707/chromedriver-mac-arm64/chromedriver");

    WebDriver driver = new ChromeDriver();

    try {
        driver.get(url);
        sleep(2);

        // Click Sign Up button
        driver.findElement(By.id("signin2")).click();
        sleep(2);

        // Enter Username
        driver.findElement(By.id("sign-username")).sendKeys("ayush_test");

        // Enter Password (intentionally weak)
        driver.findElement(By.id("sign-password")).sendKeys("123");

        // Click Sign Up inside modal
        driver.findElement(By.xpath("//button[text()='Sign up']")).click();

        sleep(3);

        // Handle alert (important!)
        driver.switchTo().alert().accept();

        // Screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("demoblaze_screenshot.png"));

        System.out.println("Screenshot taken!");

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        driver.quit();
    }
}

	// public static void officeworks_registration_page(String url) {

	// 	// ✅ ChromeDriver path (make sure correct)
	// 	System.setProperty("webdriver.chrome.driver",
	// 			"/Users/ayushindapure/Desktop/TRIMESTER 3 - ASSIGNMENTS/SOFTWARE TESTING - SIT707/chromedriver-mac-arm64/chromedriver");

	// 	System.out.println("Fire up chrome browser.");
	// 	WebDriver driver = new ChromeDriver();

	// 	sleep(2);

	// 	// Open website
	// 	driver.get(url);

	// 	// 🔹 First name
	// 	WebElement firstname = driver.findElement(By.id("firstname"));
	// 	firstname.sendKeys("Ayush");

	// 	// 🔹 Last name (FIXED BUG HERE)
	// 	WebElement lastname = driver.findElement(By.id("lastname"));
	// 	lastname.sendKeys("Indapure");

	// 	// 🔹 Email
	// 	WebElement email = driver.findElement(By.id("email"));
	// 	email.sendKeys("ayush@test.com");

	// 	// 🔹 Password (weak to trigger error)
	// 	WebElement password = driver.findElement(By.id("password"));
	// 	password.sendKeys("123");

	// 	// 🔹 Confirm Password
	// 	WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
	// 	confirmPassword.sendKeys("123");

	// 	// 🔹 Click "Create account"
	// 	WebElement button = driver.findElement(By.xpath("//button[contains(text(),'Create account')]"));
	// 	button.click();

	// 	// Wait for error message to appear
	// 	sleep(3);

	// 	// 🔹 Take Screenshot
	// 	try {
	// 		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	// 		FileUtils.copyFile(src, new File("officeworks_screenshot.png"));
	// 		System.out.println("Screenshot saved!");
	// 	} catch (Exception e) {
	// 		e.printStackTrace();
	// 	}

	// 	sleep(2);

	// 	driver.quit();
	// }
}