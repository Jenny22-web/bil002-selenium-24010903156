Feature: Giriş ve çıkış
  SauceDemo kullanıcısı geçerli bilgilerle giriş yapabilmeli,
  geçersiz bilgilerde anlamlı bir hata mesajı görmeli ve çıkış yapabilmeli.

  Background:
    Given giriş sayfasındayım

  Scenario: Geçerli kullanıcı giriş yapar
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    Then "Products" başlıklı ürünler sayfasını görmeliyim

  Scenario Outline: Geçersiz bilgilerle giriş reddedilir
    When "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    Then "<mesaj>" hata mesajını görmeliyim

    Examples:
      | kullanici       | sifre        | mesaj                                                                     |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user   | yanlis_sifre | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |

  Scenario: Kullanıcı menüden çıkış yapar
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    And menüden çıkış yaparsam
    Then giriş formunu tekrar görmeliyim