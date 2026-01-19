import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException {

        //Selenium WebDriver
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector(".form-group input[name='name']")).sendKeys("Ish");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("Pass");
		driver.findElement(By.cssSelector("#exampleCheck1")).click();
		
		
		//DRopDown
		WebElement dropdown = driver.findElement(By.cssSelector("#exampleFormControlSelect1"));
		Select select = new Select(dropdown);
		select.selectByIndex(1);
		
		driver.findElement(By.cssSelector("#inlineRadio2")).click();
		driver.findElement(By.cssSelector("input[name='bday']")).sendKeys("01/01/1998");
		driver.findElement(By.cssSelector(".btn.btn-success")).click();
		
		
	}

}
