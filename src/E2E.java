import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class E2E {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		 driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.xpath("//*[@id='ctl00_mainContent_ddl_originStation1_CTXT']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@value='MAA']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//a[@value='ATQ'])[2]")).click();
		
		driver.findElement(By.cssSelector("input[name*='friendsandfamily']")).click();
		
		driver.findElement(By.id("divpaxinfo")).click();
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
        //assertion
        Assert.assertTrue(driver.findElement(By.id("divpaxinfo")).isDisplayed());
       
        Thread.sleep(2000);
        //For Loop
        for (int i=1;i<5;i++)
        {
        	driver.findElement(By.cssSelector("#fdivpaxOptions span[id='hrefIncAdt']")).click();
        }
        driver.findElement(By.cssSelector("input[id='btnclosepaxoption']")).click();
        driver.findElement(By.className(".btn-find-flight-home input[name='ctl00$mainContent$btn_FindFlights']")).click();
	}

}
