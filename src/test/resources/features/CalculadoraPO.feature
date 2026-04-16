# language: pt
Funcionalidade: Calculos

  Esquema do Cenario: Calculo entre numeros
    Dado que acesso a Calculadora
    E faco a "<operacao>" de <num1> e <num2>
    Quando clico no botao igual
    Entao verifico o <resultado>

    Exemplos:
      | operacao    | num1 | num2 | resultado |
      | dividir     |    6 |    2 |         3 |
      | multiplicar |    5 |    4 |        20 |
      | subtrair    |    8 |    1 |         7 |
