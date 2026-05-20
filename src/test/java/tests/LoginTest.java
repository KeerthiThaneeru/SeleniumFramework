package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
public class LoginTest {
	WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/login");
        Thread.sleep(2000);
        loginPage = new LoginPage(driver);
    }

    public void goToLoginPage() throws InterruptedException {
        driver.manage().deleteAllCookies();
        driver.get("https://demoqa.com/login");
        Thread.sleep(4000);
        driver.navigate().refresh();
        Thread.sleep(1000);
    }

    @Test(priority = 1)
    public void testValidLogin() throws InterruptedException {
        goToLoginPage();
        loginPage.enterUsername("Keerthi123");   // ← your username
        loginPage.enterPassword("Keerthi@123");  // ← your password
        loginPage.clickLogin();
        Thread.sleep(2000);

        String url = driver.getCurrentUrl();
        System.out.println("Test 1 URL: " + url);
        Assert.assertTrue(url.contains("profile"), "✅ Valid Login successful!");
    }

    @Test(priority = 2)
    public void testLoginCombined() throws InterruptedException {
        goToLoginPage();
        loginPage.login("Keerthi123", "Keerthi@123");  // ← your credentials
        Thread.sleep(4000);

        String url = driver.getCurrentUrl();
        System.out.println("Test 2 URL: " + url);
        Assert.assertTrue(url.contains("profile"), "✅ Combined Login successful!");
    }

    @Test(priority = 3)
    public void testInvalidLogin() throws InterruptedException {
        goToLoginPage();
        loginPage.login("wronguser", "wrongpass");
        Thread.sleep(4000);

        String url = driver.getCurrentUrl();
        System.out.println("Test 3 URL: " + url);
        Assert.assertTrue(url.contains("login"), "✅ Invalid login handled!");
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
