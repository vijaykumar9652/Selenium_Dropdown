package multi_dropdrop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class place_order_multiDD {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		//mobile no
		driver.findElement(By.id("keypoint")).sendKeys("1234567890");
		Thread.sleep(1000);
		//gender
		WebElement gender=driver.findElement(By.id("select40"));
		Select s1=new Select(gender);
		s1.selectByVisibleText("Male");
		Thread.sleep(1000);
		//country
		WebElement country=driver.findElement(By.xpath("(//select[@id='select-multiple-native'])[1]"));
		s1=new Select(country);
		s1.selectByVisibleText("India");
		Thread.sleep(2000);
		//state
		WebElement state=driver.findElement(By.xpath("(//select[@id='select-multiple-native'])[2]"));
		s1=new Select(state);
		s1.selectByVisibleText("Telangana");
		Thread.sleep(500);
		s1.selectByVisibleText("Assam");
		Thread.sleep(1000);
		//city
		WebElement city=driver.findElement(By.xpath("(//select[@id='select-multiple-native'])[3]"));
		s1=new Select(city);
		s1.selectByVisibleText("Hyderabad");
		Thread.sleep(500);
		s1.selectByVisibleText("Mahabubabad");
		Thread.sleep(1000);
		//quantity
		WebElement quantity=driver.findElement(By.xpath("(//select[contains(@class,'border-0')])[3]"));
		s1=new Select(quantity);
		s1.selectByVisibleText("2");
		Thread.sleep(1000);
		//continue
		driver.findElement(By.xpath("(//button[@type='submit'])")).click();
		//payment mode
		driver.findElement(By.xpath("(//input[@name='Attended'])[6]")).click();
		Thread.sleep(1000);
		//like your order to be delivered
		driver.findElement(By.xpath("(//input[@name='Willing'])[1]")).click();
		Thread.sleep(1000);
		//continue
		driver.findElement(By.id("btn")).click();
		Thread.sleep(1000);
		//receive notifications 
		driver.findElement(By.id("domain2")).click();
		Thread.sleep(1000);
		// receive recommendations
		driver.findElement(By.id("mode2")).click();
		Thread.sleep(1000);
		//customer assistance
		driver.findElement(By.id("mode5")).click();
		Thread.sleep(1000);
		//continue
		driver.findElement(By.xpath("(//input[@id='mode6'])[2]")).click();
		Thread.sleep(1000);
		//Optional Fields
		driver.findElement(By.xpath("(//span[contains(@class,'relative bg-gray')])[1]")).click();
		Thread.sleep(1000);
		//place order
		driver.findElement(By.id("togglers")).click();
		System.out.println("Your Order has been successfully placed!");
		driver.close();
	}

}
