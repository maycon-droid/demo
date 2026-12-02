#Equipe
- Cícero Arthur Otaviano Feitosa
- Francisco Maycon Santana Silva
- João Kyldery Catanão da Silva

## Gerenciador de Tarefas

Aplicação web desenvolvida com Java e Spring Boot para gerenciamento de tarefas, permitindo cadastrar, consultar, pesquisar e acompanhar atividades por meio de uma interface simples e intuitiva.

## 🚀 Funcionalidades

- Cadastro de tarefas.
- Listagem de tarefas cadastradas.
- Pesquisa de tarefas pelo título.
- Alteração da prioridade das tarefas.
- Conclusão de tarefas.
- Cancelamento de tarefas.
- Visualização de tarefas concluídas.
- Organização das tarefas por status.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot 4.2.0 | Framework principal |
| Spring Data JPA | Persistência de dados |
| Thymeleaf | Renderização das páginas HTML |
| H2 Database | Banco de dados |
| Maven | Gerenciamento de dependências |
| Selenium | Testes automatizados de interface |
| JUnit 5 | Testes automatizados |

## 📋 Pré-requisitos

Antes de executar o projeto, certifique-se de possuir:

- Java 21 ou superior.
- Git.
- Maven (opcional, pois o projeto possui Maven Wrapper).

## ⚙️ Como executar

### 1. Clone o repositório

```bash
git clone https://github.com/maycon-droid/demo.git
```

### 2. Entre na pasta do projeto

```bash
cd demo
```

### 3. Execute a aplicação

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

### 4. Acesse a aplicação

Abra o navegador e acesse:

```text
http://localhost:8080
```

## 🧪 Testes automatizados

O projeto possui diferentes níveis de testes para verificar o funcionamento da aplicação.

### Testes de integração

Verificam a interação entre os serviços e o banco de dados, incluindo:

- Cadastro de tarefas.
- Alteração de prioridade.
- Cancelamento de tarefas.
- Listagem por status.
- Pesquisa pelo título.

### Testes de sistema

Utilizam Selenium WebDriver para simular interações reais do usuário com a aplicação, verificando funcionalidades diretamente pela interface.

### Executar os testes

```bash
./mvnw test
```

## 📂 Estrutura do projeto

O projeto segue a organização convencional de aplicações Spring Boot:

```text
demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo/
│   │   └── resources/
│   └── test/
│       └── java/
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## 🎯 Objetivo

O projeto tem como objetivo aplicar conceitos de desenvolvimento de aplicações web utilizando Java e Spring Boot, explorando organização em camadas, persistência de dados, operações de gerenciamento de tarefas e testes automatizados.

---

Desenvolvido como projeto de estudo em desenvolvimento de software.
