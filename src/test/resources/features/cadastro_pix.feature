# language: en
Feature: Cadastrar uma chave Pix

  Como cliente no seu aplicativo bancario
  quero cadastrar um chave pix
  para recebimento de valores via pix

  @cadastra-chave-pix
  Scenario: Cadastrar uma chave pix com sucesso
    Given que eu possuo as seguintes informações validas para cadastro
     | type   | value             | accountId                            |
     | EMAIL  | pedrohe2@gmail.com | ff71c54e-16df-4f30-97f3-03d36ae1cfe5 |
    When eu faço a requisição POST de cadastro
    Then deve retornar o status code 201
    And a mensagem de retorno esperada "Pix key successfully registered with value pedrohe2@gmail.com"
    And os dados devem ser pesistidos no banco de dados

