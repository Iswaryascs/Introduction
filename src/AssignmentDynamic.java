import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentDynamic {

	public static void main(String[] args) {


		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.cssSelector("#checkBoxOption1")).click();
		String store = driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[2]")).getText();
		
		System.out.println(store);
		WebElement dropdwon = driver.findElement(By.id("dropdown-class-example"));
		Select select = new Select(dropdwon);
		select.selectByContainsVisibleText(store);
		
		driver.findElement(By.name("enter-name")).sendKeys(store);
		driver.findElement(By.id("alertbtn")).click();
		
		String alertText = driver.switchTo().alert().getText();
		if(alertText.contains(store))
		{
			System.out.println("Alert message success");
		}
		else
		{
			System.out.println("Alert message failed");
		}
		
		
	}

}
