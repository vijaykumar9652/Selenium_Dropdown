package single_dropdrop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class place_order {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		//mobile no
		driver.findElement(By.id("phone")).sendKeys("1234567890");
		Thread.sleep(2000);
		//gender
		WebElement gender=driver.findElement(By.id("select2"));
		Select s1=new Select(gender);
		s1.selectByValue("male");
		Thread.sleep(2000);
		//country
		WebElement country=driver.findElement(By.id("select3"));
		s1=new Select(country);
		s1.selectByValue("India");
		Thread.sleep(2000);
		//state
		WebElement state=driver.findElement(By.id("select5"));
		s1=new Select(state);
		s1.selectByVisibleText("Telangana");
		Thread.sleep(2000);
		//city
		WebElement city=driver.findElement(By.xpath("(//select[contains(@class,'border-0')])[5]"));
		s1=new Select(city);
		s1.selectByVisibleText("Mahabubabad");
		Thread.sleep(2000);
		//Quantity
		WebElement quantity=driver.findElement(By.id("select7"));
		s1=new Select(quantity);
		s1.selectByValue("2");
		Thread.sleep(2000);
		//continue
		driver.findElement(By.id("continuebtn")).click();
		Thread.sleep(2000);
		//payment
		driver.findElement(By.id("attended8")).click();
		Thread.sleep(2000);
		//place
		driver.findElement(By.id("willing1")).click();
		Thread.sleep(2000);
		//continue
		driver.findElement(By.id("btn")).click();
		Thread.sleep(2000);
		//notification
		driver.findElement(By.id("domain2")).click();
		Thread.sleep(2000);
		//similar product
		driver.findElement(By.id("mode2")).click();
		Thread.sleep(2000);
		//customer assistance
		driver.findElement(By.id("mode5")).click();
		Thread.sleep(2000);
		//continue
		driver.findElement(By.id("mode6")).submit();
		Thread.sleep(2000);
		//button
		driver.findElement(By.xpath("(//span[contains(@class,'relative')])[2]")).click();
		Thread.sleep(2000);
		//place order
		driver.findElement(By.id("togglers")).click();
		WebElement order=driver.findElement(By.xpath("(//p[contains(@class,'text')])[2]"));
		String text=order.getText();
		System.out.println(text);
//		if(text.contains("successfully")) {
//			System.out.println("Your Order has been successfully placed!");
//		}
//		else {
//			System.out.println("your order is not placed!");
//		}
		Thread.sleep(3000);
		driver.close();
		
		
	}
}
