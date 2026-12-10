package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Ödeme akışı: bilgi formu (/checkout-step-one), özet (/checkout-step-two), tamamlandı (/checkout-complete). */
public class OdemePage extends BasePage {

    private static final By AD = By.id("first-name");
    private static final By SOYAD = By.id("last-name");
    private static final By POSTA_KODU = By.id("postal-code");
    private static final By DEVAM_BUTONU = By.id("continue");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");
    private static final By ARA_TOPLAM = By.cssSelector("[data-test='subtotal-label']");
    private static final By BITIR_BUTONU = By.id("finish");
    private static final By TAMAMLANDI_BASLIGI = By.cssSelector("[data-test='complete-header']");

    public OdemePage(WebDriver driver) {
        super(driver);
    }

    public void bilgileriDoldur(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
        tikla(DEVAM_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }

    /** Özet sayfasındaki "Item total: $39.98" metninden sayıyı alır. */
    public double araToplam() {
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
        String metin = metin(ARA_TOPLAM);
        return Double.parseDouble(metin.substring(metin.indexOf('$') + 1));
    }

    public void siparisiTamamla() {
        tikla(BITIR_BUTONU);
    }

    public String tamamlandiMesaji() {
        wait.until(ExpectedConditions.urlContains("checkout-complete"));
        return metin(TAMAMLANDI_BASLIGI);
    }
}