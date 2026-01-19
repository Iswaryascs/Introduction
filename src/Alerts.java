import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Alerts {

	public static void main(String[] args) {


        WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		String text= "Ish";
     	driver.findElement(By.cssSelector("#name")).sendKeys(text);
		driver.findElement(By.id("alertbtn")).click();	
		System.out.println(driver.switchTo().alert().getText());
		
		driver.switchTo().alert().accept();
		
		driver.findElement(By.id("confirmbtn")).click();
	    System.out.println(driver.switchTo().alert().getText());
		
		
		
		
        driver.switchTo().alert().dismiss();
	

	}

}
