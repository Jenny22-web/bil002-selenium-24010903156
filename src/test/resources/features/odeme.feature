Feature: Ödeme (checkout)
  Müşteri sepetteki ürünler için siparişi tamamlayabilmeli;
  zorunlu alanlar boş bırakılırsa uyarı görmeli.

  Background:
    Given "standard_user" kullanıcısıyla giriş yapmışım
    And "Sauce Labs Backpack" ürününü sepete eklemişim
    And "Sauce Labs Bike Light" ürününü sepete eklemişim
    And sepete gitmişim

  Scenario: Sipariş başarıyla tamamlanır
    When ödemeye geçip "Ayse" "Yilmaz" "54050" bilgilerini girersem
    Then özet sayfasında ara toplam 39.98 dolar olmalı
    When siparişi tamamlarsam
    Then "Thank you for your order!" mesajını görmeliyim

  Scenario Outline: Eksik ödeme bilgisinde uyarı gösterilir
    When ödemeye geçip "<ad>" "<soyad>" "<postaKodu>" bilgilerini girersem
    Then ödeme formunda "<uyari>" uyarısını görmeliyim

    Examples:
      | ad   | soyad  | postaKodu | uyari                          |
      |      | Yilmaz | 54050     | Error: First Name is required  |
      | Ayse |        | 54050     | Error: Last Name is required   |
      | Ayse | Yilmaz |           | Error: Postal Code is required |