package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.OdemePage;
import tr.edu.sakarya.bil002.selenium.pages.SepetPage;
import tr.edu.sakarya.bil002.selenium.support.DriverManager;

/** Ödeme (checkout) adımları. */
public class OdemeSteps {

    private OdemePage odemePage() {
        return new OdemePage(DriverManager.getDriver());
    }

    @When("ödemeye geçip {string} {string} {string} bilgilerini girersem")
    public void odemeBilgileriniGirersem(String ad, String soyad, String postaKodu) {
        new SepetPage(DriverManager.getDriver()).odemeyeGec();
        odemePage().bilgileriDoldur(ad, soyad, postaKodu);
    }

    @Then("özet sayfasında ara toplam {double} dolar olmalı")
    public void araToplamOlmali(double beklenen) {
        assertEquals(beklenen, odemePage().araToplam(), 0.001);
    }

    @When("siparişi tamamlarsam")
    public void siparisiTamamlarsam() {
        odemePage().siparisiTamamla();
    }

    @Then("{string} mesajını görmeliyim")
    public void mesajiniGormeliyim(String beklenen) {
        assertEquals(beklenen, odemePage().tamamlandiMesaji());
    }

    @Then("ödeme formunda {string} uyarısını görmeliyim")
    public void odemeFormundaUyariGormeliyim(String beklenen) {
        assertEquals(beklenen, odemePage().hataMesaji());
    }
}