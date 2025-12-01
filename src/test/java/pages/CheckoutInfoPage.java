package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage {
    private final WebDriver driver;

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postal = By.id("postal-code");
    private final By cont = By.id("continue");

    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillInformation(String f, String l, String p) {
// Some environments (Chrome 142) might need JS fallback; this basic implementation uses sendKeys.
        driver.findElement(firstName).sendKeys(f);
        driver.findElement(lastName).sendKeys(l);
        driver.findElement(postal).sendKeys(p);
    }

    public void clickContinue() {
        driver.findElement(cont).click();
    }
}