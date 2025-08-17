package ASSIGNMEMNT;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FitPeoAutomationTest {

    public static void main(String[] args) {
        // Initialize WebDriver (Assumes ChromeDriver is in PATH)
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Initialize WebDriverWait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // Step 1: Navigate to the FitPeo Homepage
            driver.get("https://www.fitpeo.com");

            // Step 2: Navigate to the Revenue Calculator Page
            WebElement revenueCalculatorLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Revenue Calculator")));
            revenueCalculatorLink.click();

            // Step 3: Scroll down to the Slider section
//            WebElement sliderSection = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("slider-section")));
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sliderSection);

            // Step 4: Adjust the Slider to set its value to 820
            WebElement slider = driver.findElement(By.xpath(""));
            Actions move = new Actions(driver);
            move.dragAndDropBy(slider, 100,3).perform(); // Adjust this value as needed to reach 820

            // Verify the slider value is set to 820
            WebElement sliderValueField = driver.findElement(By.id("slider-text-field"));
            String sliderValueAfterMove = sliderValueField.getAttribute("value");
            if (!"820".equals(sliderValueAfterMove)) {
                throw new RuntimeException("Slider did not move to 820, current value: " + sliderValueAfterMove);
            }

            // Step 5: Update the Text Field to 560
            sliderValueField.clear();
            sliderValueField.sendKeys("560");

            // Step 6: Validate Slider Value
            int sliderValue = Integer.parseInt(sliderValueField.getAttribute("value"));
            if (sliderValue != 560) {
                throw new RuntimeException("Slider value did not update correctly, current value: " + sliderValue);
            }

            // Step 7: Select CPT Codes
            String[] cptCodes = {"CPT-99091", "CPT-99453", "CPT-99454", "CPT-99474"};
            for (String cptCode : cptCodes) {
                WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
                if (!checkbox.isSelected()) {
                    checkbox.click();
                }
            }

            // Step 8: Validate Total Recurring Reimbursement
            WebElement reimbursementHeader = driver.findElement(By.id("total-recurring-reimbursement"));
            String reimbursementText = reimbursementHeader.getText();
            if (!reimbursementText.contains("$110700")) {
                throw new RuntimeException("Reimbursement value is incorrect, current value: " + reimbursementText);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}
