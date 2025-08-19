# Contract Payment System 🚀

![Java](https://img.shields.io/badge/Java-17-blue) ![Build](https://img.shields.io/badge/build-passing-brightgreen) ![License](https://img.shields.io/badge/license-MIT-lightgrey)

## 📖 Descrição
Este projeto simula um sistema de gerenciamento de **contratos com parcelas mensais**, aplicando juros e taxas via um serviço de pagamento online. Permite cadastrar contratos, dividir em parcelas, calcular juros e taxas, e exibir todas as parcelas com data de vencimento e valor.

## ✨ Funcionalidades
- Cadastro de contratos com número, data e valor total.
- Divisão do contrato em múltiplas parcelas.
- Cálculo de juros e taxas via serviço de pagamento online.
- Impressão detalhada das parcelas com data de vencimento e valor final.
- Tratamento de exceções para entradas inválidas (datas ou valores negativos).

## 🗂 Estrutura do projeto
```
ContractSystem/
├─ src/
│  ├─ Main.java
│  ├─ model/
│  │  ├─ entities/
│  │  ├─ services/
└─ bin/
```

## 🛠 Tecnologias utilizadas
- Java 17
- Orientação a objetos (POO)
- Interface e implementação concreta para serviços de pagamento
- Tratamento de exceções
- LocalDate e formatação de datas

## 💻 Como compilar e executar
1. Abra o terminal na raiz do projeto.
2. Compile todos os arquivos Java:

```bash
javac -d bin src/model/entities/*.java src/model/services/*.java src/Main.java
```

3. Execute a aplicação:

```bash
java -cp bin Main
```

## 📝 Exemplo de execução
```
Entre os dados do contrato:
Número: 8028
Data (dd/MM/yyyy): 25/06/2018
Valor do contrato: 600.00
Entre com o número de parcelas: 3
Parcelas:
25/07/2018 - 206.04
25/08/2018 - 208.08
25/09/2018 - 210.12
```

## 👤 Autor
- Desenvolvido por **Marco Lobo**

## 📄 Licença
MIT