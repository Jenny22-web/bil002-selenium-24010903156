Feature: Ürün listesini sıralama
  Müşteri ürün listesini ada veya fiyata göre sıralayabilmeli.

  Background:
    Given "standard_user" kullanıcısıyla giriş yapmışım

  Scenario Outline: Ürünler seçilen ölçüte göre sıralanır
    When ürünleri "<secenek>" seçeneğiyle sıralarsam
    Then ilk ürün "<ilkUrun>" olmalı
    And ürünler <olcut> göre <yon> sıralanmış olmalı

    Examples:
      | secenek             | ilkUrun                           | olcut  | yon     |
      | Name (A to Z)       | Sauce Labs Backpack               | ada    | artan   |
      | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) | ada    | azalan  |
      | Price (low to high) | Sauce Labs Onesie                 | fiyata | artan   |
      | Price (high to low) | Sauce Labs Fleece Jacket          | fiyata | azalan  |