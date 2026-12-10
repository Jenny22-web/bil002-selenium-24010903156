package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.LoginPage;
import tr.edu.sakarya.bil002.selenium.pages.UrunlerPage;
import tr.edu.sakarya.bil002.selenium.support.DriverManager;

/** Giriş ve çıkış adımları. Locator yok: yalnızca page nesnelerinin metotları çağrılır. */
public class GirisSteps {

    private LoginPage loginPage() {
        return new LoginPage(DriverManager.getDriver());
    }

    private UrunlerPage urunlerPage() {
        return new UrunlerPage(DriverManager.getDriver());
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        loginPage().ac();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void girisYaparsam(String kullaniciAdi, String sifre) {
        loginPage().girisYap(kullaniciAdi, sifre);
    }

    @Given("{string} kullanıcısıyla giriş yapmışım")
    public void girisYapmisim(String kullaniciAdi) {
        loginPage().ac().girisYap(kullaniciAdi, "secret_sauce");
        assertTrue(urunlerPage().acildi(), "Giriş sonrası ürünler sayfası açılmadı");
    }

    @Then("{string} başlıklı ürünler sayfasını görmeliyim")
    public void urunlerSayfasiniGormeliyim(String baslik) {
        assertTrue(urunlerPage().acildi(), "URL inventory.html içermiyor: " + urunlerPage().mevcutUrl());
        assertEquals(baslik, urunlerPage().baslik());
    }

    @Then("{string} hata mesajını görmeliyim")
    public void hataMesajiniGormeliyim(String beklenen) {
        assertEquals(beklenen, loginPage().hataMesaji());
    }

    @When("menüden çıkış yaparsam")
    public void menudenCikisYaparsam() {
        urunlerPage().cikisYap();
    }

    @Then("giriş formunu tekrar görmeliyim")
    public void girisFormunuTekrarGormeliyim() {
        assertTrue(loginPage().girisFormuGorunuyor(), "Giriş formu görünmüyor");
        assertTrue(!loginPage().mevcutUrl().contains("inventory"), "Hâlâ ürünler sayfasındayım");
    }
}