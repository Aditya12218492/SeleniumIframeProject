package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IframePage {
    WebDriver driver;
    By iframe = By.id("mce_0_ifr");
    By textBox = By.id("tinymce");

    public IframePage(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToIframe() {
        driver.switchTo().frame(driver.findElement(iframe));
    }

    public void enterText(String text) {
        driver.findElement(textBox).clear();
        driver.findElement(textBox).sendKeys(text);
    }

    public void switchBack() {
        driver.switchTo().defaultContent();
    }
}
