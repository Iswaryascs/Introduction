import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.com/ref=nav_logo");
		
		Actions a= new Actions(driver);
		
		WebElement movehover = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		a.moveToElement(movehover).build().perform();
		
		WebElement serach = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
		
		a.moveToElement(serach).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
		
		//Right Click
		a.moveToElement(movehover).contextClick().build().perform();
		

	}

}
