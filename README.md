# Trabalho POO - Cálculo de IMC

## Descrição
Este trabalho calcula o Índice de Massa Corporal (IMC) de uma pessoa e de um atleta, aplicando os conceitos de POO: encapsulamento, herança e polimorfismo.

## Como executar
1. Abra a pasta `src` no IntelliJ ou outra IDE Java.
2. Compile e execute `Main.java`.
3. O console mostrará o IMC da pessoa comum e o IMC ajustado do atleta.

## Paradigmas aplicados
- **Encapsulamento:** atributos privados em `Pessoa` com getters e setters.
- **Herança:** `Atleta` herda de `Pessoa`.
- **Polimorfismo:** método `calcularIMC()` sobrescrito em `Atleta`.