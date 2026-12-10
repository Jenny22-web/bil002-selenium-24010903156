package tr.edu.sakarya.bil002.selenium.support;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Tarayıcıyı (Chrome) açar, kapatır ve senaryo boyunca aynı WebDriver'ı paylaştırır.
 * Sürücü (chromedriver) Selenium Manager tarafından otomatik indirilir.
 * Headless mod: mvn test -Dheadless=true  (veya mvn test -Pheadless)
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void start() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900");
        options.addArguments("--disable-notifications");
        // Chrome'un "şifreniz bir veri ihlalinde bulundu" açılır penceresi testleri bozmasın
        options.addArguments("--disable-features=PasswordLeakDetection");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        // Örtük (implicit) bekleme kullanılmıyor; tüm beklemeler WebDriverWait ile açık yapılır.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        DRIVER.set(driver);
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}