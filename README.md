# Desafio Técnico: Receita Federal - Processamento Batch 🦁

## 📝 Contexto
Processamento de arquivos grandes (Big Data) onde a performance e a capacidade de reiniciar em caso de falha são cruciais. O sistema deve ler um CSV, aplicar regras complexas de cálculo de imposto e salvar o resultado no banco, tudo isso sem estourar a memória RAM.

## 🚀 Requisitos Funcionais
1.  **Leitura:** Ler um arquivo `contribuintes.csv` contendo CPF, Nome e Renda Anual.
2.  **Processamento:** Calcular a alíquota do Imposto de Renda baseada na renda.
3.  **Escrita:** Salvar no banco de dados apenas o resultado (CPF e Valor do Imposto).
4.  **Chunking:** Processar de 10 em 10 registros.

## 🧠 Conceitos-Chave & Arquitetura
* **Job, Step & Tasklet:** A hierarquia do Spring Batch.
* **Chunk-Oriented Processing:** Ler -> Processar -> Escrever (em blocos).
* **Transaction Management:** Se o registro 9 falhar, o bloco inteiro de 10 sofre rollback? Como configurar?

## 🛠️ Tecnologias
* Java 17 / Spring Boot 3
* Spring Batch 5
* H2 Database

## 📂 Formato do CSV (src/main/resources/dados.csv)
```csv
cpf,nome,renda
111.111.111-11,Joao Silva,30000
222.222.222-22,Maria Souza,50000
333.333.333-33,Carlos Rico,150000
444.444.444-44,Ana Estagiaria,10000