import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FramesAssignment {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Nested Frames")).click();
		//to know how many frames
		System.out.println(driver.findElements(By.tagName("frame")).size());
		driver.switchTo().frame(driver.findElement(By.name("frame-top")));
		//driver.switchTo().frame(driver.findElement(By.name("frameset-middle")));
		driver.switchTo().frame("frame-middle");//name, Id , Index can be passed
		
		System.out.println(driver.findElement(By.id("content")).getText());
		driver.switchTo().defaultContent();// back to normal

	}

}
