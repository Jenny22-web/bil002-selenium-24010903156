Feature: Alışveriş sepeti
  Müşteri ürünleri sepete ekleyip çıkarabilmeli; sepet simgesi ürün sayısını göstermeli.

  Background:
    Given "standard_user" kullanıcısıyla giriş yapmışım

  Scenario: Sepete tek ürün eklenir
    When "Sauce Labs Backpack" ürününü sepete eklersem
    Then sepet simgesinde 1 yazmalı
    When sepete gidersem
    Then sepette "Sauce Labs Backpack" ürününü görmeliyim

  Scenario: Birden fazla ürün eklenince sepet simgesi güncellenir
    When "Sauce Labs Backpack" ürününü sepete eklersem
    And "Sauce Labs Bike Light" ürününü sepete eklersem
    And "Sauce Labs Onesie" ürününü sepete eklersem
    Then sepet simgesinde 3 yazmalı

  Scenario: Sepetten ürün çıkarılır
    Given "Sauce Labs Bolt T-Shirt" ürününü sepete eklemişim
    And sepete gitmişim
    When sepetten "Sauce Labs Bolt T-Shirt" ürününü çıkarırsam
    Then sepet boş olmalı