# 🛒 Sales API — Desafio Técnico
API REST permite **criar vendas** e **gerar relatórios consolidados por vendedor**, incluindo **total de vendas** e **média diária** no período informado.

## 🚀 Tecnologias Utilizadas

A aplicação foi construída utilizando:
* **Java 21**
* **Spring Boot 3**
* **Spring Web**
* **Spring Data JPA**
* **H2 Database** (banco de dados em memória para desenvolvimento/testes)
* **Maven**

## 📌 Funcionalidades

### 1. ✔ Criar uma Venda
O *endpoint* de criação de venda permite registrar uma nova transação.

Uma venda possui os seguintes campos:
* **`id`**: Identificador único (gerado automaticamente).
* **`saleDate`**: Data da venda (ex: `AAAA-MM-DD`).
* **`saleValue`**: Valor monetário da venda.
* **`sellerId`**: ID único do vendedor.
* **`sellerName`**: Nome do vendedor.

### 2. ✔ Gerar Relatório de Vendas por Vendedor
Este *endpoint* gera um relatório analítico para um ou mais vendedores em um período específico.

O relatório consolidado retorna, para cada vendedor:
| Campo | Descrição |
| :--- | :--- |
| **Nome do Vendedor** | O nome do vendedor. |
| **Total de Vendas no Período** | Soma de todos os valores de venda (`saleValue`) registrados no período. |
| **Média Diária de Vendas** | Calculada como $\frac{\text{Total de Vendas}}{\text{Dias Distintos com Vendas}}$. |

> **Nota:** A média considera apenas os **dias distintos** dentro do período informado em que o vendedor realizou pelo menos uma venda, excluindo dias sem transações.
