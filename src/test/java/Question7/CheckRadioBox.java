package Question7;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckRadioBox {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    // ─────────────────────────────────────────
    // SETUP
    // ─────────────────────────────────────────
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // ─────────────────────────────────────────
    // HELPER — Remove footer ad
    // ─────────────────────────────────────────
    public void removeAd() {
        try {
            js.executeScript("document.querySelector('footer').remove();");
            js.executeScript("document.querySelector('#fixedban').remove();");
        } catch (Exception e) {
            System.out.println("Ad already removed");
        }
    }

    // ─────────────────────────────────────────
    // TEST 1 — Checkbox (Check & Uncheck)
    // ─────────────────────────────────────────
    @Test(priority = 1)
    public void testCheckbox() throws InterruptedException {

        driver.get("https://demoqa.com/checkbox");
        Thread.sleep(2000);
        removeAd();

        // ✅ Fixed selector — click the label directly
        WebElement homeCheckbox = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='tree-node-home']")
            )
        );

        // Step 1 — Scroll to element first
        js.executeScript("arguments[0].scrollIntoView(true);", homeCheckbox);
        Thread.sleep(500);

        // Step 2 — Click to SELECT
        homeCheckbox.click();
        Thread.sleep(1000);
        System.out.println("Checkbox clicked!");

        // Step 3 — Verify success message appears
        WebElement successMsg = driver.findElement(By.id("result"));
        String resultText = successMsg.getText();
        System.out.println("Result Text: " + resultText);
        Assert.assertTrue(resultText.contains("home"), "✅ Home checkbox selected!");

        // Step 4 — Click again to DESELECT
        homeCheckbox.click();
        Thread.sleep(1000);
        System.out.println("Checkbox deselected!");

        // Step 5 — Verify result disappears
        boolean isResultGone = driver.findElements(By.id("result")).isEmpty();
        System.out.println("Result gone after deselect: " + isResultGone);
        Assert.assertTrue(isResultGone, "✅ Checkbox deselected successfully!");
    }

    // ─────────────────────────────────────────
    // TEST 2 — Radio Button
    // ─────────────────────────────────────────
    @Test(priority = 2)
    public void testRadioButton() throws InterruptedException {

        driver.get("https://demoqa.com/radio-button");
        Thread.sleep(2000);
        removeAd();

        // ── Radio Button 1 — Yes ──
        WebElement yesRadio = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("label[for='yesRadio']")
            )
        );
        yesRadio.click();
        Thread.sleep(1000);

        // Verify Yes is selected
        String text = driver.findElement(By.className("mt-3")).getText();
        System.out.println("Selected: " + text);
        Assert.assertTrue(text.contains("Yes"), "✅ Yes Radio selected!");

        // ── Radio Button 2 — Impressive ──
        WebElement impressiveRadio = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("label[for='impressiveRadio']")
            )
        );
        impressiveRadio.click();
        Thread.sleep(1000);

        // Verify Impressive is selected
        text = driver.findElement(By.className("mt-3")).getText();
        System.out.println("Selected: " + text);
        Assert.assertTrue(text.contains("Impressive"), "✅ Impressive Radio selected!");

        // ── Radio Button 3 — No (Disabled) ──
        WebElement noRadio = driver.findElement(
            By.cssSelector("input[id='noRadio']")
        );
        boolean isEnabled = noRadio.isEnabled();
        System.out.println("No Radio Button Enabled: " + isEnabled);
        Assert.assertFalse(isEnabled, "✅ No Radio is disabled as expected!");
    }

    // ─────────────────────────────────────────
    // TEST 3 — Multiple Checkboxes
    // ─────────────────────────────────────────
    @Test(priority = 3)
    public void testMultipleCheckboxes() throws InterruptedException {

        driver.get("https://demoqa.com/checkbox");
        Thread.sleep(2000);
        removeAd();

        // ✅ Fixed — Expand using the toggle button next to Home
        WebElement expandBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.rct-collapse.rct-collapse-btn")
            )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", expandBtn);
        Thread.sleep(500);
        expandBtn.click();
        Thread.sleep(1000);
        System.out.println("Tree expanded!");

        // Step 2 — Select Desktop checkbox
        WebElement desktopCheckbox = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='tree-node-desktop']")
            )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", desktopCheckbox);
        Thread.sleep(500);
        desktopCheckbox.click();
        Thread.sleep(1000);
        System.out.println("Desktop checkbox selected!");

        // Step 3 — Verify Desktop selected
        String result = driver.findElement(By.id("result")).getText();
        System.out.println("Result: " + result);
        Assert.assertTrue(result.contains("desktop"), "✅ Desktop selected!");

        // Step 4 — Select Documents checkbox
        WebElement documentsCheckbox = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='tree-node-documents']")
            )
        );
        js.executeScript("arguments[0].scrollIntoView(true);", documentsCheckbox);
        Thread.sleep(500);
        documentsCheckbox.click();
        Thread.sleep(1000);
        System.out.println("Documents checkbox selected!");

        // Step 5 — Verify both selected
        result = driver.findElement(By.id("result")).getText();
        System.out.println("Result: " + result);
        Assert.assertTrue(result.contains("desktop"), "✅ Desktop still selected!");
        Assert.assertTrue(result.contains("documents"), "✅ Documents selected!");
    }

    // ─────────────────────────────────────────
    // TEARDOWN
    // ─────────────────────────────────────────
    @AfterClass
    public void teardown() {
        driver.quit();
    }
}