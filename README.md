# CineLog

Cadastro de filmes via console, feito em Java. O projeto foi desenvolvido como solução para o desafio técnico **CineLog** (Java Iniciante).

Os dados ficam apenas em memória: ao encerrar o programa, o catálogo e os favoritos são apagados.

## Requisitos

- **JDK 25 ou superior** (o código usa a classe `IO`, como em `IO.println`)
- Nenhuma dependência externa

Para conferir a versão instalada:

```bash
java -version
javac -version
```

## Como compilar e executar

Baixe ou clone este repositório, abra o terminal na pasta dos arquivos `.java` e execute:

```bash
javac *.java
java Main
```

## Funcionalidades

**Catálogo de filmes**

- Cadastrar filme (título, diretor, gênero, ano de lançamento e nota)
- Listar todos os filmes
- Buscar filme por ID
- Editar um campo do filme: título, diretor, ano, gênero ou nota
- Remover filme por ID

**Favoritos**

- Adicionar um filme aos favoritos pelo ID, sem repetição
- Ver os filmes favoritos
- Remover um filme dos favoritos, mantendo-o no catálogo

## Menu

```text
=== MENU HANDLER ===
1- Cadastrar filme
2- Listar filmes
3- Buscar filme
4- Editar filme
5- Remover filme
6- Adicionar favoritos
7- Ver favoritos
8- Remover favoritos
0- Sair
```

## Como usar

1. Escolha a opção `1` e responda às perguntas para cadastrar um filme.
2. Use a opção `2` para ver o ID de cada filme. Os IDs são gerados automaticamente, começando em `0`.
3. Informe esse ID para buscar, editar, remover ou favoritar um filme.

Gêneros disponíveis: `ACAO`, `COMEDIA`, `DRAMA`, `ROMANCE`, `TERROR`, `SUSPENSE`, `FANTASIA`, `MISTERIO` e `ANIMACAO`. No cadastro, escolha o gênero pelo número exibido na tela.

Nos campos numéricos (opção do menu, ID, ano, gênero e nota), digite apenas números. Em notas com casas decimais, use ponto: `8.5`.

## Estrutura do projeto

| Arquivo | Responsabilidade |
|---|---|
| `Main.java` | Ponto de entrada: cria os objetos e inicia o menu |
| `MenuHandler.java` | Lê o que o usuário digita e executa as opções do menu |
| `Movie.java` | Representa um filme |
| `Generos.java` | Enum com os gêneros disponíveis |
| `MovieRepository.java` | Guarda os filmes em um `HashMap<Long, Movie>` |
| `Favorites.java` | Controla a lista de favoritos |
