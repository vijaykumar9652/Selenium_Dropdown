package Based_on_selection;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook_signup_DOB {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com");
		WebElement create=driver.findElement(By.xpath("(//a[contains(text(),'Create')])[1]"));
		create.click();
		//day
		WebElement day=driver.findElement(By.id("day"));
		Select s1= new Select(day);
		s1.selectByIndex(27);
		Thread.sleep(2000);
		//month
		WebElement month=driver.findElement(By.id("month"));
		s1= new Select(month);
		s1.selectByVisibleText("Aug");
		Thread.sleep(2000);
		//year
		WebElement year=driver.findElement(By.id("year"));
		s1= new Select(year);
		s1.selectByValue("1947");
		Thread.sleep(2000);
		driver.close();
		
		

	}

}
