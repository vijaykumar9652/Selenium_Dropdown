package ASSIGNMEMNT;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class sample1 {

	public static void main(String[] args) {
		   
		        // Initialize WebDriver
		        WebDriver driver = new ChromeDriver();
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		        try {
		            driver.get("https://fitpeo.com");

		            // Step 2: Navigate to the Revenue Calculator Page
		            WebElement revenueCalculatorLink = driver.findElement(By.linkText("Revenue Calculator")); // Update locator if necessary
		            revenueCalculatorLink.click();

		            // Step 3: Scroll down to the Slider section
		            WebElement sliderSection = driver.findElement(By.id("slider-section-id")); // Update with the actual id
		            js.executeScript("arguments[0].scrollIntoView(true);", sliderSection);

		            // Step 4: Adjust the Slider to set its value to 820
		            WebElement slider = driver.findElement(By.id("slider-id")); // Update with the actual id
		            js.executeScript("arguments[0].value=820;", slider);
		            Thread.sleep(1000); // wait for the text field to update

		            // Verify that the bottom text field value is updated to 820
		            WebElement textField = driver.findElement(By.id("text-field-id")); // Update with the actual id
		            String textFieldValue = textField.getAttribute("value");
		            if ("820".equals(textFieldValue)) {
		                System.out.println("Test Passed: The value is correctly set to 820.");
		            } else {
		                System.out.println("Test Failed: The value is not set to 820.");
		            }

		        } catch (Exception e) {
		            e.printStackTrace();
		        } finally {
		            // Close the browser
		            driver.quit();
		        }
	}
}
