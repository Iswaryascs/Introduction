import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DynamicDropDown {

	public static void main(String[] args) throws InterruptedException {
      WebDriver driver = new EdgeDriver();
      
      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
      Thread.sleep(7000);
      
      System.out.println(driver.findElement(By.xpath("(//*[@id='ctl00_mainContent_ddl_originStation1_CTXT'])")).getText());
      Thread.sleep(5000);
      
      driver.findElement(By.xpath("//*[@id='ctl00_mainContent_ddl_originStation1_CTXT']")).click();
      
     // driver.findElement(By.xpath("//select[@id='ctl00_mainContent_ddl_originStation1']")).click();	
      driver.findElement(By.xpath("//a[@value='MAA']")).click();
      ////a[@value='BLR']
      Thread.sleep(5000);
      driver.findElement(By.xpath("//a[@value='BLR']")).click();
	}

}
