# Biblioteca Java POO

Sistema de gerenciamento de biblioteca em linha de comando, desenvolvido em Java para praticar Programação Orientada a Objetos (classes, encapsulamento, herança e persistência simples em arquivos de texto).

## Figura

![Figura do projeto](Diagrama.jpeg)

## Funcionalidades

**Sem login**
- Registrar-se como cliente (nome, idade e senha).

**Login** (nome e senha, validados no arquivo `registro`)

| Perfil | Opções disponíveis |
|---|---|
| `admin` | Registrar funcionário, listar livros, adicionar livro, excluir livro |
| `funcionario` | Listar livros, adicionar livro |
| cliente | Listar livros |

**Livros**
- Cadastro com título, autor, edição, seção, fileira, coluna e ano.
- Os livros são gravados no arquivo `livros` e carregados na inicialização.

## Estrutura do projeto

```
.
├── Main.java            # Menu, login e fluxo principal
├── Objetos/
│   ├── Biblioteca.java  # Gerencia livros, clientes e funcionários
│   ├── Livro.java
│   ├── Pessoa.java      # Pessoa.Cliente e Pessoa.Funcionario
│   └── Arquivo.java     # Leitura e escrita nos arquivos de texto
├── registro             # Usuários cadastrados
└── livros               # Acervo de livros
```

## Formato dos arquivos de dados

Os campos são separados por ` , ` (vírgula com espaços).

`registro`
```
nome , idade , senha , funcao , salario
Matheus , 30 , 25000 , admin , 10000
```
Clientes têm apenas três campos: `nome , idade , senha`.

`livros`
```
titulo , autor , edicao , secao , fileira , coluna , ano
Dom Casmurro , Machado de Assis , 5 , Romance , 0 , 2 , 1899
```

## Como executar

### Requisitos
- JDK 25 ou superior (o projeto usa `main` sem argumentos e a classe `IO`).
- Terminal aberto na raiz do projeto, onde ficam os arquivos `registro` e `livros`.

### Passos

1. Clone o repositório:
   ```bash
   git clone https://github.com/lindemberg-nunes-cavalcante-junior/Biblioteca_Java_POO.git
   cd Biblioteca_Java_POO
   ```
2. Compile:
   ```bash
   javac Objetos/*.java Main.java
   ```
3. Execute:
   ```bash
   java Main
   ```
4. No menu inicial, digite `1` para fazer login ou `2` para se registrar.