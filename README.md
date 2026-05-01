# 🌟 AuraQuest API

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Quarkus](https://img.shields.io/badge/Quarkus-3.28.2-4695EB?style=for-the-badge&logo=quarkus&logoColor=white)
![Oracle](https://img.shields.io/badge/Oracle-Database-F80000?style=for-the-badge&logo=oracle&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED?style=for-the-badge&logo=docker&logoColor=white)

API RESTful desenvolvida para a plataforma de gamificação **AuraQuest**. O sistema foca no desenvolvimento profissional (Upskilling) e bem-estar dos colaboradores, utilizando mecânicas de jogos (XP, Missões, Trilhas) para incentivar o engajamento.

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Arquitetura e Tecnologias](#-arquitetura-e-tecnologias)
- [Configuração do Banco de Dados](#-configuração-do-banco-de-dados)
- [Acesso Online](#-acesso-online)
- [Documentação da API](#-documentação-da-api)
- [Estrutura do Projeto](#-estrutura-do-projeto)

---

## 📖 Sobre o Projeto

A **AuraQuest API** serve como o backend para uma aplicação que combina **Saúde Mental** e **Crescimento Profissional**. Através de uma anamnese inicial (questionário), o sistema recomenda trilhas personalizadas. Os usuários ganham pontos de experiência (XP) ao completar missões e registrar seus sentimentos diários.

---

## 🚀 Funcionalidades

* **Gestão de Usuários:** Cadastro, login e sistema de pontuação (XP).
* **Anamnese Inteligente:** Questionário inicial para mapear skills desejadas e interesses.
* **Trilhas de Aprendizado:** Recomendação de trilhas de "Upskilling" ou "Bem-Estar" baseadas nas respostas do usuário.
* **Sistema de Missões:** Início de missões, acompanhamento de progresso e conclusão com recompensa automática de XP.
* **Diário de Bem-Estar:** Registro diário de sentimentos e feedback, com validação para impedir múltiplos registros no mesmo dia.
* **Gamificação:** Atualização automática de XP ao completar tarefas e missões.

---

## 🛠 Arquitetura e Tecnologias

* **Linguagem:** Java 21
* **Framework:** Quarkus 3.28.2 (Supersonic Subatomic Java)
* **Banco de Dados:** Oracle Database
* **Persistência:** JDBC puro com padrão DAO (Data Access Object)
* **Mapeamento de Objetos:** ModelMapper
* **Validação:** Hibernate Validator (Bean Validation)
* **Documentação:** OpenAPI / Swagger UI
* **Build Tool:** Maven
* **Containerização:** Docker

---

## 🗄 Configuração do Banco de Dados

O projeto está configurado para conectar a um banco de dados Oracle.

### Scripts SQL
* **Criação de Tabelas:** O arquivo `tabela.sql` na raiz do projeto contém os comandos DDL para criar as tabelas `T_USUARIO`, `T_TRILHA`, `T_MISSAO`, `T_DIARIO_BEM_ESTAR`, `T_PERGUNTA`, `T_OPCAO` e `T_USUARIO_RESPOSTA`.
* **Carga Inicial:** O arquivo `src/main/resources/import.sql` popula o banco com dados iniciais (Trilhas, Perguntas, Opções) e reseta os contadores de `IDENTITY`.

---

## 🌐 Acesso Online

A API já está implantada e disponível publicamente. Você não precisa executar o projeto localmente para testar os endpoints.

**Acesse a aplicação através da URL pública:**
👉 **[https://auraquestapi-fiapdb.onrender.com/q/swagger-ui/#/](https://auraquestapi-fiapdb.onrender.com/q/swagger-ui/#/)**

---

## 📚 Documentação da API

A documentação completa e interativa dos endpoints (Swagger UI) pode ser acessada diretamente pelo link acima.

* **Swagger UI:** `https://auraquestapi-fiapdb.onrender.com/q/swagger-ui/#/`
* **OpenAPI JSON:** `https://auraquestapi-fiapdb.onrender.com/q/openapi`

### Principais Endpoints

#### 👤 Usuários (`/usuarios`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/usuarios` | Cadastra um novo usuário. |
| `POST` | `/usuarios/login` | Realiza login (retorna dados do usuário). |
| `GET` | `/usuarios/{id}` | Busca detalhes e XP de um usuário. |
| `PUT` | `/usuarios/{id}` | Atualiza dados de um usuário. |
| `DELETE` | `/usuarios/{id}` | Remove um usuário. |

#### 🛣️ Trilhas (`/trilhas`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/trilhas` | Lista todas as trilhas disponíveis. |
| `GET` | `/trilhas/recomendadas/{idUsuario}` | Lista trilhas baseadas no perfil do usuário. |
| `GET` | `/trilhas/{id}` | Busca detalhes de uma trilha específica. |

#### 🎯 Missões (`/missoes`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/missoes` | Inicia uma nova missão em uma trilha. |
| `GET` | `/missoes/usuario/{idUsuario}` | Lista missões ativas do usuário. |
| `PUT` | `/missoes/{id}/progresso` | Atualiza o progresso (0-100%) da missão. |

#### 📝 Diário de Bem-Estar (`/diarios`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/diarios` | Registra o sentimento do dia (1-4) e feedback. |
| `GET` | `/diarios/usuario/{id}` | Histórico de registros do usuário. |

#### ❓ Questionário (Anamnese) (`/questionario`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/questionario` | Carrega perguntas e opções disponíveis. |
| `POST` | `/questionario/respostas` | Salva as respostas do usuário para recomendação. |

---

## 📂 Estrutura do Projeto
```text
src/main/java/br/com/fiap/auraquest
├── bean/          # Configurações de Beans (ex: ModelMapper)
├── dao/           # Data Access Objects (Acesso ao Banco)
├── dto/           # Data Transfer Objects (Requests/Responses)
├── exception/     # Tratamento global de exceções
├── model/         # Classes de Modelo (Entidades)
└── resource/      # Controllers REST (Endpoints)

```
---

## 👨‍💻 Equipe

Projeto acadêmico desenvolvido por:

| Integrante | RM |
| :--- | :--- |
| **Kaiky Pereira Rodrigues Da Silva** | 564578 |
| **Leandro Guarido de Oliveira** | 561760 |
| **Gabriel Costa Solano** | 562325 |
