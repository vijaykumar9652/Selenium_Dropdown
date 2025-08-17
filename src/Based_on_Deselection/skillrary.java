package Based_on_Deselection;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class skillrary {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapp.skillrary.com/");
		WebElement cars=driver.findElement(By.id("cars"));
		Select s1=new Select(cars);
		if(s1.isMultiple()) {
			s1.selectByValue("99");
			Thread.sleep(1000);
			s1.selectByValue("299");
			Thread.sleep(1000);
			s1.selectByValue("399");
			Thread.sleep(1000);
//			s1.deselectAll();
			s1.deselectByValue("99");
			Thread.sleep(1000);
			s1.deselectByValue("299");
			Thread.sleep(1000);
			s1.deselectByValue("399");
			Thread.sleep(3000);
			driver.close();
		}
		else {
			System.out.println("it is single dropdown option");
			driver.close();
		}

	}

}
