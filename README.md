# 🏎️ Simulador de Condução Veicular - Java POO

Um simulador de console interativo desenvolvido em Java que replica o funcionamento e as regras de segurança da transmissão de um carro manual real.

O projeto foi construído focando nos pilares da **Programação Orientada a Objetos (POO)** e na aplicação estrita de regras de negócio.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (JDK 17/21)
* **IDE:** IntelliJ IDEA
* **Entrada de Dados:** `java.util.Scanner`

## ⚙️ Regras de Negócio Implementadas
* **Estado Inicial:** O veículo sempre inicia desligado, em ponto morto (Marcha 0) e a 0 km/h.
* **Bloqueio de Funções:** O carro desligado ou em ponto morto não pode acelerar.
* **Transmissão Sequencial:** O sistema impede que o usuário "pule" marchas (ex: ir da 1ª direto para a 3ª). A troca deve ser estritamente de uma em uma.
* **Limites de Velocidade por Marcha:** Cada uma das 6 marchas possui um limite eletrônico de velocidade máxima e mínima:
    * `1ª Marcha`: 0km/h a 20km/h
    * `2ª Marcha`: 21km/h a 40km/h
    * `3ª Marcha`: 41km/h a 60km/h
    * `4ª Marcha`: 61km/h a 80km/h
    * `5ª Marcha`: 81km/h a 100km/h
    * `6ª Marcha`: 101km/h a 120km/h (Velocidade máxima do veículo)
* **Segurança em Curvas:** O veículo só tem estabilidade para virar para a esquerda/direita se estiver em uma velocidade segura entre 1km/h e 40km/h.
* **Desligamento Seguro:** O motor só pode ser desligado se o veículo estiver totalmente parado (0 km/h) e em ponto morto (Marcha 0).