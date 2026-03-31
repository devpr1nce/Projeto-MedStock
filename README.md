# 🏥 MedStock - Sistema de Gestão de Suprimentos Hospitalares

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-brightgreen?style=for-the-badge)

## 💻 Sobre o Projeto

O **MedStock** é uma aplicação *Console-based* desenvolvida em Java, focada no controle rígido e seguro de inventário e suprimentos médicos.

Inspirado em fluxos reais de sistemas de gestão hospitalar (como prontuários eletrônicos e EMRs), este projeto nasceu da necessidade de aplicar conceitos avançados de engenharia de software para resolver dores críticas do setor de HealthTech: **a prevenção de furos de estoque e a garantia da segurança do paciente.**

Diferente de sistemas de estoque comuns, o ambiente hospitalar não permite margem para erros. Por isso, a arquitetura do MedStock foi desenhada com forte validação de regras de negócio, utilizando tratamento rigoroso de exceções personalizadas para blindar a aplicação contra operações inválidas.

## ⚙️ Funcionalidades

- **Gestão de Inventário:** Cadastro de itens hospitalares (medicamentos, insumos, equipamentos) com definição de estoque mínimo de segurança.
- **Movimentação Segura:** Sistema de saída de materiais protegido por regras de negócio rígidas.
- **Relatório de Itens Críticos:** Geração de relatórios analíticos mapeando materiais que atingiram o estoque mínimo e necessitam de reposição imediata junto aos fornecedores.
- **Tratamento de Falhas (Fail-Fast):** Emissão de alertas customizados no sistema em caso de tentativas de retiradas maiores que o saldo disponível ou interações não permitidas.

## 🛠️ Tecnologias e Conceitos Aplicados

Este projeto foi construído puramente com **Java SE**, com o objetivo de consolidar os pilares fundamentais da linguagem antes da implementação de frameworks web:

- **Programação Orientada a Objetos (POO):** Classes, Herança, Encapsulamento e Polimorfismo.
- **Arquitetura em Camadas:** Separação clara entre *Entities* (Domínio), *Services* (Regras de Negócio) e *Application* (Interface/Console).
- **Tratamento de Exceções Customizadas:** Criação de classes como `EstoqueException` para separar erros de sistema de violações de regras de negócio.
- **Java Collections:** Utilização de `List` e `ArrayList` para armazenamento, manipulação e filtragem de dados em memória.

## 🚀 Próximos Passos (Roadmap)

A evolução contínua deste projeto visa a transformação em uma solução SaaS completa:

- [ ] **Persistência de Dados:** Implementação de JPA/Hibernate acoplado a um banco de dados relacional (PostgreSQL).
- [ ] **Web API:** Migração da lógica core para uma API RESTful utilizando **Spring Boot** (Arquitetura MVC).
- [ ] **Automação de Preços (Web Scraping):** Integração com **JSOUP / Selenium** para atuar como *webcrawler*, buscando e comparando automaticamente preços de reposição em catálogos de fornecedores online.

## 👨‍💻 Autor

Desenvolvedor Back-end com foco no ecossistema Java (Spring Boot). Graduando em Análise e Desenvolvimento de Sistemas, possuo vivência prévia com suporte técnico focado em sistemas de gestão hospitalar (Tasy EMR). Essa experiência me proporcionou uma visão sistêmica sobre a criticidade dos processos de saúde, permitindo que eu desenvolva códigos não apenas performáticos, mas altamente alinhados às regras de negócio e às necessidades reais dos usuários da área da saúde.

---
*Projeto desenvolvido para fins de estudo e portfólio.*