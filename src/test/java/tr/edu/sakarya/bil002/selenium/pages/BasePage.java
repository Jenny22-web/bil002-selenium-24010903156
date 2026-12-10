package tr.edu.sakarya.bil002.selenium.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfa nesnelerinin ortak atası.
 * Bekleme stratejisi: her etkileşimden önce WebDriverWait + ExpectedConditions (en fazla 10 sn).
 * Thread.sleep kullanılmaz.
 */
public abstract class BasePage {

    protected static final String BASE_URL = "https://www.saucedemo.com/";

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement gorunurOlmasiniBekle(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tikla(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void yaz(By locator, String metin) {
        WebElement alan = gorunurOlmasiniBekle(locator);
        alan.clear();
        if (metin != null && !metin.isEmpty()) {
            alan.sendKeys(metin);
        }
    }

    protected String metin(By locator) {
        return gorunurOlmasiniBekle(locator).getText().trim();
    }

    protected List<WebElement> hepsiGorunurOlsun(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected boolean varMi(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    public String mevcutUrl() {
        return driver.getCurrentUrl();
    }
}