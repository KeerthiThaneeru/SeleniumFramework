package com.keerthi.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://demoqa.com/text-box");
	driver.manage().window().maximize();
	driver.findElement(By.id("userName")).sendKeys("Thaneeru");
	driver.findElement(By.id("userEmail")).sendKeys("Keerthi@gmail.com");
	driver.findElement(By.id("currentAddress")).sendKeys("Guntur");
	driver.findElement(By.id("permanentAddress")).sendKeys("Guntur");
	((JavascriptExecutor) driver).executeScript(
		    "arguments[0].scrollIntoView(true);", driver.findElement(By.id("submit")));
	Thread.sleep(5000);
	driver.findElement(By.id("submit")).click();
	Thread.sleep(5000);
	driver.close();		
	}
}
