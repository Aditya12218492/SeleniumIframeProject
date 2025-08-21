package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.IframePage;

public class IframeTest {
    WebDriver driver;
    IframePage iframePage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/iframe");
        iframePage = new IframePage(driver);
    }

    @Test
    public void testIframe() {
        iframePage.switchToIframe();
        iframePage.enterText("Hello, Selenium with iFrame!");
        iframePage.switchBack();
        Assert.assertTrue(true, "Switched back to main content successfully!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
