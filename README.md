# BIL 002 — Kısım 2: SauceDemo Web Otomasyonu (Selenium + Cucumber)

**Öğrenci:** Josefina Elawar Da Costa — 24010903156

## Seçilen uygulama

**https://www.saucedemo.com** — otomasyon için hazırlanmış, herkese açık bir demo e-ticaret sitesi.
Neden seçildi: giriş, ürün listeleme/sıralama, sepet ve ödeme akışları gerçekçi ve kararlıdır;
CAPTCHA veya gerçek ödeme yoktur; sitenin kendi demo hesapları (`standard_user`, `locked_out_user` / `secret_sauce`) kullanılır.

## Test edilen akışlar

| Feature dosyası | Sayfa / işlev | Senaryo sayısı | Pozitif / negatif |
|---|---|---|---|
| `giris.feature` | Giriş + çıkış | 6 (1 Scenario Outline × 4 örnek) | 2 pozitif, 4 negatif |
| `urun_siralama.feature` | Ürün listesi sıralama | 4 (1 Scenario Outline × 4 örnek) | 4 pozitif |
| `sepet.feature` | Sepete ekleme / çıkarma | 3 | 3 pozitif |
| `odeme.feature` | Ödeme (checkout) | 4 (1 Scenario Outline × 3 örnek) | 1 pozitif, 3 negatif |

## Proje yapısı (Page Object Model)

```
src/test/java/tr/edu/sakarya/bil002/selenium/
├── pages/        BasePage, LoginPage, UrunlerPage, SepetPage, OdemePage  ← locator ve eylemler
├── stepdefs/     GirisSteps, UrunSepetSteps, OdemeSteps, Hooks           ← yalnızca page metotlarını çağırır
├── runner/       CucumberTestRunner                                       ← JUnit 5 @Suite
└── support/      DriverManager                                            ← Chrome'u açar/kapatır
src/test/resources/features/   giris, urun_siralama, sepet, odeme .feature
```

- **Bekleme stratejisi:** `BasePage` içinde `WebDriverWait` (10 sn) + `ExpectedConditions`
  (`visibilityOfElementLocated`, `elementToBeClickable`, `urlContains`, `invisibilityOfElementLocated`).
  `Thread.sleep` ve örtük bekleme kullanılmaz.
- **Ekran görüntüsü:** başarısız senaryoda `Hooks` (`@After`) ekran görüntüsünü `target/screenshots/` altına kaydeder ve rapora ekler.

## Çalıştırma

Gereksinimler: Java 17, Maven, Google Chrome (sürücüyü Selenium Manager otomatik indirir).

```bash
mvn test                     # Chrome penceresi açılarak
mvn test -Dheadless=true     # pencere açılmadan (CI)
```

HTML rapor: `target/cucumber-report/cucumber.html`

GitHub Actions: her push'ta testler headless Chrome ile çalışır (`.github/workflows/ci.yml`).