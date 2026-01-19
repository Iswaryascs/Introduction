import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators3 {

	public static void main(String[] args) {
		
		WebDriver driver= new EdgeDriver();	
		//driver.get("https://rahulshettyacademy.com/practice-project");
	//	System.out.println(driver.findElement(By.xpath("//form/div/div[1]/following-sibling :: div[2]")).getText());
	//moving from one sibling from other
		
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElement(By.xpath("//header/div/button[3]/parent::div/button[2]")).getText());
		// traversing from child to parent
	}
	

}
