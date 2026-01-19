import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeWait {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		//Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		
		driver.findElement(By.cssSelector("#username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("#password")).sendKeys("learning");
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#okayBtn")));	
		driver.findElement(By.cssSelector("#okayBtn")).click();
		 WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-control']"));
		 Select select = new Select(dropdown);
		 select.selectByIndex(2);
		 driver.findElement(By.cssSelector("#terms")).click();
		 driver.findElement(By.cssSelector("#signInBtn")).click();
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".nav-link.btn.btn-primary")));
		 List <WebElement> product = driver.findElements(By.cssSelector(".btn.btn-info"));
		 
		 for (int i=0; i<product.size();i++)
		 {
			 product.get(i).click();
		 }
		 driver.findElement(By.cssSelector(".nav-link.btn.btn-primary")).click();
		 

		 
		
		
		

	}

}
