# language: en
Feature: Cadastro de Paciente na Clínica Odontológica

  Como um atendente da clínica
  Eu quero cadastrar um novo paciente via API
  Para que ele possa realizar agendamentos futuros

  @ignore @integration @cadastra-paciente
  Scenario: Cadastrar um novo paciente com sucesso e validar persistência
    Given que possuo dados válidos de um paciente chamado "João Silva" com CPF "11122233344"
    When eu enviar a requisição de cadastro para a API de pacientes
    Then o status code da resposta deve ser 201
    And garanto diretamente no banco que o paciente foi salvo com o email correto
    And deve retorna os dados cadastrado do paciente