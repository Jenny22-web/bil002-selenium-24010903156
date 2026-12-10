package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/** Ürün listesi sayfası: /inventory.html (sıralama, sepete ekleme, menü/çıkış). */
public class UrunlerPage extends BasePage {

    private static final By SAYFA_BASLIGI = By.cssSelector("[data-test='title']");
    private static final By URUN_ADLARI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By URUN_FIYATLARI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SIRALAMA = By.cssSelector("[data-test='product-sort-container']");
    private static final By SEPET_ROZETI = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By SEPET_LINKI = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By MENU_BUTONU = By.id("react-burger-menu-btn");
    private static final By CIKIS_LINKI = By.id("logout_sidebar_link");

    public UrunlerPage(WebDriver driver) {
        super(driver);
    }

    public String baslik() {
        return metin(SAYFA_BASLIGI);
    }

    public boolean acildi() {
        return wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    public List<String> urunAdlari() {
        return hepsiGorunurOlsun(URUN_ADLARI).stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<Double> urunFiyatlari() {
        return hepsiGorunurOlsun(URUN_FIYATLARI).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public void sirala(String secenekMetni) {
        new Select(gorunurOlmasiniBekle(SIRALAMA)).selectByVisibleText(secenekMetni);
    }

    /** Ürün adından "Add to cart" butonunu bulur: ör. "Sauce Labs Backpack" → add-to-cart-sauce-labs-backpack */
    public void sepeteEkle(String urunAdi) {
        tikla(By.cssSelector("[data-test='add-to-cart-" + slug(urunAdi) + "']"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='remove-" + slug(urunAdi) + "']")));
    }

    public void listedenCikar(String urunAdi) {
        tikla(By.cssSelector("[data-test='remove-" + slug(urunAdi) + "']"));
    }

    public int sepetteKacUrunVar() {
        if (!varMi(SEPET_ROZETI)) {
            return 0;
        }
        return Integer.parseInt(metin(SEPET_ROZETI));
    }

    public void sepeteGit() {
        tikla(SEPET_LINKI);
    }

    public void cikisYap() {
        tikla(MENU_BUTONU);
        tikla(CIKIS_LINKI);
    }

    private static String slug(String urunAdi) {
        return urunAdi.toLowerCase().replace(" ", "-");
    }
}