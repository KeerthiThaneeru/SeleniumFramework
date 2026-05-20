package Question4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {
	WebDriver driver;
	@BeforeClass
	public void  LaunchBrowser(){
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demoqa.com/select-menu");
	}
	@Test
	public void Dropdown() throws InterruptedException {

	    // 1. Select Value (React dropdown)
	    driver.findElement(By.id("react-select-2-input")).click();
	    Thread.sleep(500);
	    driver.findElement(By.xpath("//div[text()='Group 1, option 1']")).click();
	    System.out.println("Select Value Selected: Group 1, option 1");
	    Thread.sleep(1000);

	    // 2. Old Style Select Menu (<select> tag)
	    WebElement oldStyle = driver.findElement(By.id("oldSelectMenu"));
	    Select select = new Select(oldStyle);
	    select.selectByVisibleText("Blue");
	    System.out.println("Old Style Selected: Blue");
	    Thread.sleep(1000);

	    // 3. Select One (React dropdown)
	    driver.findElement(By.id("selectOne")).click();
	    Thread.sleep(500);
	    driver.findElement(By.xpath("//div[contains(text(),'Dr.')]")).click();
	    System.out.println("Select One Selected: Dr.");
	}

	@AfterClass
	public void Close() {
		driver.close();
	}

}
