import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Scope {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//To get count of all links in webpage
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//To get count of links in footer
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		//System.out.println(footerdriver.findElements(By.xpath("//td//ul[1]//a")).size());
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		
		//To get count of links in left of footer
		WebElement columnDriver= footerdriver.findElement(By.xpath("//td[1]//ul"));
		System.out.println(columnDriver.findElements(By.tagName("a")).size());
		
		//Click on each link on the column and check if pages are opening
		for(int i=1;i<columnDriver.findElements(By.tagName("a")).size();i++)
		{
			String clickOnLink = Keys.chord(Keys.CONTROL,Keys.ENTER);
			columnDriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnLink);
		}
			
		//open all the child table
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
				
		}
		
	}

}
