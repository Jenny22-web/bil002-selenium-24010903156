package tr.edu.sakarya.bil002.selenium.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.selenium.support.DriverManager;

/** Her senaryodan önce tarayıcıyı açar, sonra kapatır. Başarısız senaryoda ekran görüntüsü alır. */
public class Hooks {

    @Before
    public void tarayiciyiAc() {
        DriverManager.start();
    }

    @After
    public void tarayiciyiKapat(Scenario scenario) throws IOException {
        if (scenario.isFailed() && DriverManager.getDriver() != null) {
            byte[] ekran = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(ekran, "image/png", scenario.getName());
            Path klasor = Paths.get("target", "screenshots");
            Files.createDirectories(klasor);
            String dosyaAdi = scenario.getName().replaceAll("[^a-zA-Z0-9]+", "_") + ".png";
            Files.write(klasor.resolve(dosyaAdi), ekran);
        }
        DriverManager.quit();
    }
}