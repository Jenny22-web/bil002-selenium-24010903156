package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.SepetPage;
import tr.edu.sakarya.bil002.selenium.pages.UrunlerPage;
import tr.edu.sakarya.bil002.selenium.support.DriverManager;

/** Ürün listesi (sıralama) ve sepet adımları. */
public class UrunSepetSteps {

    private UrunlerPage urunlerPage() {
        return new UrunlerPage(DriverManager.getDriver());
    }

    private SepetPage sepetPage() {
        return new SepetPage(DriverManager.getDriver());
    }

    // ---------- Sıralama ----------

    @When("ürünleri {string} seçeneğiyle sıralarsam")
    public void urunleriSiralarsam(String secenek) {
        urunlerPage().sirala(secenek);
    }

    @Then("ilk ürün {string} olmalı")
    public void ilkUrunOlmali(String beklenen) {
        assertEquals(beklenen, urunlerPage().urunAdlari().get(0));
    }

    @Then("ürünler {word} göre {word} sıralanmış olmalı")
    public void urunlerSiralanmisOlmali(String olcut, String yon) {
        if (olcut.equals("ada")) {
            List<String> gercek = urunlerPage().urunAdlari();
            List<String> beklenen = new ArrayList<>(gercek);
            beklenen.sort(yon.equals("artan") ? Comparator.naturalOrder() : Comparator.reverseOrder());
            assertEquals(beklenen, gercek);
        } else {
            List<Double> gercek = urunlerPage().urunFiyatlari();
            List<Double> beklenen = new ArrayList<>(gercek);
            beklenen.sort(yon.equals("artan") ? Comparator.naturalOrder() : Comparator.reverseOrder());
            assertEquals(beklenen, gercek);
        }
    }

    // ---------- Sepet ----------

    @When("{string} ürününü sepete eklersem")
    @Given("{string} ürününü sepete eklemişim")
    public void urunuSepeteEklersem(String urunAdi) {
        urunlerPage().sepeteEkle(urunAdi);
    }

    @Then("sepet simgesinde {int} yazmalı")
    public void sepetSimgesindeYazmali(int adet) {
        assertEquals(adet, urunlerPage().sepetteKacUrunVar());
    }

    @When("sepete gidersem")
    @Given("sepete gitmişim")
    public void sepeteGidersem() {
        urunlerPage().sepeteGit();
    }

    @Then("sepette {string} ürününü görmeliyim")
    public void sepetteUrunuGormeliyim(String urunAdi) {
        assertTrue(sepetPage().urunAdlari().contains(urunAdi),
                "Sepette beklenen ürün yok. Sepet: " + sepetPage().urunAdlari());
    }

    @When("sepetten {string} ürününü çıkarırsam")
    public void sepettenCikarirsam(String urunAdi) {
        sepetPage().sepettenCikar(urunAdi);
    }

    @Then("sepet boş olmalı")
    public void sepetBosOlmali() {
        assertTrue(sepetPage().urunAdlari().isEmpty(), "Sepet boş değil: " + sepetPage().urunAdlari());
    }
}