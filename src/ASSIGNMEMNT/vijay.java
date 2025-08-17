package ASSIGNMEMNT;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class vijay {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.fitpeo.com/revenue-calculator");
		Thread.sleep(4000);
		//driver.findElement(By.linkText("Revenue Calculator")).click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 200)");
		Thread.sleep(4000);
		WebElement pass=driver.findElement(By.xpath("//input[@aria-orientation=\"horizontal\"]"));
		for(; ;) {
			if(pass.getAttribute("value").contains("820")) {
				break;
			}
			pass.sendKeys(Keys.ARROW_RIGHT);
			
		}
			Thread.sleep(3000);
			pass.clear();
			Thread.sleep(1000);
			WebElement d=driver.findElement(By.xpath("//input[@type='number']"));
			JavascriptExecutor js1=(JavascriptExecutor)driver;
			js1.executeScript("arguments[0].value='820'", d);
			Thread.sleep(3000);
			
			js.executeScript("window.scrollBy(0, 200)");
			
//			select the check boxes for CPT-99091, CPT-99453, CPT-99454, and CPT-99474
			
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
	
			WebElement Ele1 = driver.findElement(By.xpath("//p[contains(text(),'Total Recurring Reimbursement for all Patients Per Month:')]/p"));
			String text = Ele1.getText();
			System.out.println(text);
			if(text.equals("110700"))
				System.out.println("Total Recurring Reimbursement for all Patients Per Month: shows the value "+text);
			else
				System.out.println("Total Recurring Reimbursement for all Patients Per Month: shows the value "+text);
				
//			driver.quit();
	}
}
