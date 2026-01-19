import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//JavascriptExecutor class
		JavascriptExecutor js = (JavascriptExecutor) driver;//cast
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(4000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		//To sum the numbers in table
		List<WebElement> value = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum =0;
		for(int i=0;i<value.size();i++)
		{
			sum = sum + (Integer.parseInt(value.get(i).getText()));
			
		}
		System.out.println(sum);
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		Assert.assertEquals(sum, total);
		
		List<WebElement> value1= driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		int sum1=0;
		for(int j=0; j<value1.size();j++)
		{
			sum1= sum1+ (Integer.parseInt(value1.get(j).getText()));
		}
		System.out.println(sum1);
		
		//Assignment
		System.out.println(driver.findElements(By.cssSelector(".table-display tr")).size());
		System.out.println(driver.findElements(By.cssSelector(".table-display tr th")).size());
		List<WebElement> print = driver.findElements(By.cssSelector(".table-display tr:nth-child(3) td"));
		for(int k=0;k<print.size();k++)
		{
			System.out.println(print.get(k).getText());
		}
		
	}

}
