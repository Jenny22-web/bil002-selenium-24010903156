package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Sepet sayfası: /cart.html */
public class SepetPage extends BasePage {

    private static final By SAYFA_BASLIGI = By.cssSelector("[data-test='title']");
    private static final By SEPETTEKI_URUN_ADLARI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ODEME_BUTONU = By.id("checkout");

    public SepetPage(WebDriver driver) {
        super(driver);
    }

    public String baslik() {
        wait.until(ExpectedConditions.urlContains("cart.html"));
        return metin(SAYFA_BASLIGI);
    }

    public List<String> urunAdlari() {
        wait.until(ExpectedConditions.urlContains("cart.html"));
        return driver.findElements(SEPETTEKI_URUN_ADLARI).stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }

    public void sepettenCikar(String urunAdi) {
        By buton = By.cssSelector("[data-test='remove-" + urunAdi.toLowerCase().replace(" ", "-") + "']");
        tikla(buton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(buton));
    }

    public void odemeyeGec() {
        tikla(ODEME_BUTONU);
    }
}