# 🏦 BancoOrbia

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Paradigma-POO-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

> Simulação de um banco digital desenvolvido em Java com foco em Programação Orientada a Objetos (POO), aplicando conceitos como herança, abstração, encapsulamento e interfaces.

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias](#-tecnologias)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Como Executar](#-como-executar)
- [Exemplo de Uso](#-exemplo-de-uso)
- [Autor](#-autor)

---

## 💡 Sobre o Projeto

O **BancoOrbia** é um projeto desenvolvido durante o curso de **Programação Orientada a Objetos da DIO**, simulando as operações de um banco digital. O projeto aplica na prática os pilares do POO em Java, utilizando **classes abstratas**, **interfaces** e **herança** para modelar contas bancárias do tipo Corrente e Poupança.

---

## ✅ Funcionalidades

- [x] 💰 **Depósito** — Adiciona saldo à conta
- [x] 💸 **Saque** — Retira saldo da conta
- [x] 🔁 **Transferência** — Transfere valores entre contas (Corrente ↔ Poupança)
- [x] 📄 **Extrato** — Exibe agência, número da conta e saldo atual

---

## 🛠 Tecnologias

- **[Java JDK 11+](https://www.oracle.com/java/technologies/javase-downloads.html)** — Linguagem principal
- **[Maven](https://maven.apache.org/)** — Gerenciamento de dependências
- **POO** — Herança, Abstração, Encapsulamento e Interfaces

---

## 📁 Estrutura do Projeto

```
BancoDigital/
├── src/
│   └── BancoOrbia/
│       ├── iConta.java          # Interface com contrato das operações bancárias
│       ├── Conta.java           # Classe abstrata com lógica base das contas
│       ├── ContaCorrente.java   # Conta corrente com extrato próprio
│       ├── ContaPoupança.java   # Conta poupança com extrato próprio
│       └── Play.java            # Classe principal com exemplos de uso
├── .idea/
├── pom.xml
└── README.md
```

### Diagrama de Classes

```
        «interface»
          iConta
        +sacar()
        +depositar()
        +transferir()
        +imprimirExtrato()
              ▲
              |
        Conta (abstract)
        -agencia: int
        -conta: int
        -saldo: double
        +sacar()
        +depositar()
        +transferir()
        #imprimirInfosComuns()
         /             \
ContaCorrente     ContaPoupança
+imprimirExtrato()  +imprimirExtrato()
```

---

## 🚀 Como Executar

### Pré-requisitos

- [Java JDK 11+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Maven](https://maven.apache.org/install.html)

### Passos

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/BancoDigital.git

# Acesse a pasta do projeto
cd BancoDigital

# Compile e execute com Maven
mvn compile
mvn exec:java -Dexec.mainClass="BancoOrbia.Play"
```

---

## 💻 Exemplo de Uso

```java
// Criando contas
Conta cc = new ContaCorrente();
Conta pp = new ContaPoupança();

// Operações
cc.depositar(100);
cc.transferir(50, pp);

// Extratos
cc.imprimirExtrato();
pp.imprimirExtrato();
```

**Saída esperada:**
```
 ====== Extrato da Conta Corrente ======
Agencia: 1
Conta: 1
Saldo: 50,00

 ====== Extrato da Conta Poupança ======
Agencia: 1
Conta: 2
Saldo: 50,00
```

---

## 👨‍💻 Autor

Feito com ❤️ durante o curso de java da [DIO](https://www.dio.me/).

[![GitHub](https://img.shields.io/badge/GitHub-gabbp-dev-181717?style=for-the-badge&logo=github)](https://github.com/seu-usuario)
