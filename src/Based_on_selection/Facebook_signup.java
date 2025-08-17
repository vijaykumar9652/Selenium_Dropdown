package Based_on_selection;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Facebook_signup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com");
		WebElement create=driver.findElement(By.xpath("(//a[contains(text(),'Create')])[1]"));
		create.click();
		//first name
		WebElement firstname=driver.findElement(By.name("firstname"));
		firstname.sendKeys("vijaykumar");
		//surname
		WebElement surname=driver.findElement(By.name("lastname"));
		surname.sendKeys("banoth");
		//mobile no
		WebElement mobileno=driver.findElement(By.name("reg_email__"));
		mobileno.sendKeys("1234567890");
		//new password
		WebElement newpwd=driver.findElement(By.name("reg_passwd__"));
		newpwd.sendKeys("vijay");
		//day
		WebElement Day_=driver.findElement(By.id("day"));
		Select s1=new Select(Day_);
		s1.selectByIndex(14);
		Thread.sleep(1000);
		//month
		WebElement Month_=driver.findElement(By.id("month"));
		s1=new Select(Month_);
		s1.selectByVisibleText("Aug");
		//year
		WebElement year_=driver.findElement(By.id("year"));
		s1=new Select(year_);
		s1.selectByValue("1947");
		//gender
		WebElement gender=driver.findElement(By.xpath("(//input[@name='sex'])[2]"));
		gender.click();
		Thread.sleep(1000);
		//submit details
		driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
		Thread.sleep(2000);
		if(gender.isEnabled()&&gender.isSelected()) {
			System.out.println("test case is passed");
			driver.quit();
		}
		else {
			System.out.println("test case is failed");
			driver.quit();
		}
	}
}
