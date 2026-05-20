package Question6;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;


public class WindowHandles {
	 WebDriver driver;
	    WebDriverWait wait;

	    // ─────────────────────────────────────────
	    // SETUP
	    // ─────────────────────────────────────────
	    @BeforeClass
	    public void setup() throws InterruptedException {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/browser-windows");

	        // Wait for page to load fully
	        Thread.sleep(2000);

	        // ✅ Remove sticky footer ad that blocks button clicks
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("document.querySelector('footer').remove();");

	        // Initialize WebDriverWait — 10 seconds
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    // ─────────────────────────────────────────
	    // HELPER — removes ad and scrolls to button
	    // ─────────────────────────────────────────
	    public void removeAdAndScroll() {
	        try {
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("document.querySelector('footer').remove();");
	            js.executeScript("window.scrollTo(0, 300);");
	        } catch (Exception e) {
	            System.out.println("Footer already removed");
	        }
	    }

	    // ─────────────────────────────────────────
	    // TEST 1 — Open New Window and verify title
	    // ─────────────────────────────────────────
	    @Test(priority = 1)
	    public void testNewWindow() throws InterruptedException {

	        removeAdAndScroll();

	        // Step 1 — Save parent window handle
	        String parentWindow = driver.getWindowHandle();
	        System.out.println("Parent Window: " + parentWindow);

	        // Step 2 — Click New Window button
	        WebElement windowBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.id("windowButton"))
	        );
	        windowBtn.click();
	        Thread.sleep(2000); // ✅ Wait for new window to fully load

	        // Step 3 — Get all window handles
	        Set<String> allWindows = driver.getWindowHandles();
	        System.out.println("Total Windows Open: " + allWindows.size());

	        // Step 4 — Switch to child window
	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }

	        // Step 5 — Wait for child title to load, then verify
	        wait.until(ExpectedConditions.titleIs("This is a sample page"));
	        String childTitle = driver.getTitle();
	        System.out.println("Child Window Title: " + childTitle);
	        Assert.assertEquals(childTitle, "This is a sample page");

	        // Step 6 — Close child and switch back to parent
	        driver.close();
	        driver.switchTo().window(parentWindow);
	        System.out.println("✅ Test 1 Passed — Switched back to Parent");
	    }

	    // ─────────────────────────────────────────
	    // TEST 2 — Open New Tab and verify title
	    // ─────────────────────────────────────────
	    @Test(priority = 2)
	    public void testNewTab() throws InterruptedException {

	        // ✅ Remove ad again — it reappears after switching windows
	        removeAdAndScroll();
	        Thread.sleep(1000);

	        // Step 1 — Save parent window handle
	        String parentWindow = driver.getWindowHandle();
	        System.out.println("Parent Window: " + parentWindow);

	        // Step 2 — Click New Tab button
	        WebElement tabBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.id("tabButton"))
	        );
	        tabBtn.click();
	        Thread.sleep(2000); // ✅ Wait for new tab to fully load

	        // Step 3 — Get all window handles
	        Set<String> allWindows = driver.getWindowHandles();
	        System.out.println("Total Tabs Open: " + allWindows.size());

	        // Step 4 — Switch to new tab
	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }

	        // Step 5 — Wait for title and verify
	        wait.until(ExpectedConditions.titleIs("This is a sample page"));
	        String tabTitle = driver.getTitle();
	        System.out.println("New Tab Title: " + tabTitle);
	        Assert.assertEquals(tabTitle, "This is a sample page");

	        // Step 6 — Close tab and switch back to parent
	        driver.close();
	        driver.switchTo().window(parentWindow);
	        System.out.println("✅ Test 2 Passed — Switched back to Parent");
	    }

	    // ─────────────────────────────────────────
	    // TEST 3 — Multiple Windows
	    // ─────────────────────────────────────────
	    @Test(priority = 3)
	    public void testMultipleWindows() throws InterruptedException {

	        // ✅ Remove ad again before interacting
	        removeAdAndScroll();
	        Thread.sleep(1000);

	        // Step 1 — Save parent window handle
	        String parentWindow = driver.getWindowHandle();

	        // Step 2 — Open 2 windows with wait between clicks
	        WebElement windowBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.id("windowButton"))
	        );
	        windowBtn.click();
	        Thread.sleep(1500); // ✅ Wait between clicks

	        removeAdAndScroll();
	        windowBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.id("windowButton"))
	        );
	        windowBtn.click();
	        Thread.sleep(1500);

	        // Step 3 — Get all handles
	        Set<String> allWindows = driver.getWindowHandles();
	        System.out.println("Total Windows Open: " + allWindows.size());

	        // Step 4 — Loop through all child windows and close them
	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                System.out.println("Child Window Title: " + driver.getTitle());
	                driver.close();
	            }
	        }

	        // Step 5 — Switch back to parent
	        driver.switchTo().window(parentWindow);
	        System.out.println("✅ Test 3 Passed — Back to Parent: " + driver.getTitle());
	    }

	    // ─────────────────────────────────────────
	    // TEARDOWN
	    // ─────────────────────────────────────────
	    @AfterClass
	    public void teardown() {
	        driver.quit();
	    }
}

