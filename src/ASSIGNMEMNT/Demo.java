package ASSIGNMEMNT;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		STEP-1:Navigate to the FitPeo Home page
		driver.get("https://www.fitpeo.com");
//		STEP-2:Navigate to the Revenue Calculator Page
		driver.findElement(By.linkText("Revenue Calculator")).click();
		Thread.sleep(2000);
//		STEP-3:Scroll Down to the Slider section
		WebElement scroll=driver.findElement(By.xpath("//span[contains(text(),'Patients')]"));
		Actions a1=new Actions(driver);
		a1.scrollToElement(scroll);
		WebElement textfield = driver.findElement(By.xpath("//input[contains(@class,'MuiInputBase')]"));
		textfield.click();
//		STEP-4:Adjust the Slider
		Robot rb=new Robot();
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_A);
		rb.keyPress(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_A);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_8);
		rb.keyRelease(KeyEvent.VK_8);
		rb.keyPress(KeyEvent.VK_2);
		rb.keyRelease(KeyEvent.VK_2);
		rb.keyPress(KeyEvent.VK_0);
		rb.keyRelease(KeyEvent.VK_0);
		Thread.sleep(2000);
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_A);
		rb.keyPress(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_A);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(2000);
//		STEP-5:Update the Text Field
		rb.keyPress(KeyEvent.VK_5);
		rb.keyRelease(KeyEvent.VK_5);
		rb.keyPress(KeyEvent.VK_6);
		rb.keyRelease(KeyEvent.VK_6);
		rb.keyPress(KeyEvent.VK_0);
		rb.keyRelease(KeyEvent.VK_0);
		Thread.sleep(2000);
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_A);
		rb.keyPress(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_BACK_SPACE);
		rb.keyRelease(KeyEvent.VK_A);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(2000);
//		STEP-6:Validate Slider Value
		rb.keyPress(KeyEvent.VK_8);
		rb.keyRelease(KeyEvent.VK_8);
		rb.keyPress(KeyEvent.VK_2);
		rb.keyRelease(KeyEvent.VK_2);
		rb.keyPress(KeyEvent.VK_0);
		rb.keyRelease(KeyEvent.VK_0);
		Thread.sleep(1000);
//		STEP-7:select the check boxes for CPT-99091, CPT-99453, CPT-99454, and CPT-99474
		List<WebElement> cptCodes = driver.findElements(By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 inter css-1s3unkt']"));			
		for (WebElement Products : cptCodes)
		{
			String text = Products.getText();
			if(text.equals("CPT-99091"))
				driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
			else if(text.equals("CPT-99453"))
				driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
			else if(text.equals("CPT-99454"))
				driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
			else if(text.equals("CPT-99474"))
				driver.findElement(By.xpath("(//input[@type='checkbox'])[8]")).click();
		}
//		STEP-8:Validate Total Recurring Reimbursement
		Thread.sleep(1000);
		WebElement scroll2=driver.findElement(By.xpath("(//div[contains(@class,'MuiBox-root')])[22]"));
		a1.scrollToElement(scroll2).perform();
		Thread.sleep(1000);
		WebElement Total_Recurring=driver.findElement(By.xpath("(//p[contains(text(),'$')])[2]"));
        String reimbursementText = Total_Recurring.getText();
        if (reimbursementText.contains("$110700")) {
        	System.out.println("test case is passed");
        }
        else {
        	System.out.println("test case is failed");
        }
//      STEP-9:Verify that the header displaying shows the value $110700.	
        
//		driver.close();
		

	}
}
