import java.util.List;
import java.util.Scanner;

//public class MenuHandler {
//    private final Scanner sc;
//    private final MovieRepository repositorio;
//    private final ServicoFavorito servicoFavorito;
//
//    public MenuHandler(FilmeRepositorio repositorio, ServicoFavorito servicoFavorito) {
//        this.sc = new Scanner(System.in);
//        this.repositorio = repositorio;
//        this.servicoFavorito = servicoFavorito;
//    }
//
//    public void iniciar() {
//        while (true) {
//            exibirMenu();
//            String opcao = sc.nextLine().trim();
//
//            switch (opcao) {
//                case "1" -> cadastrarFilme();
//                case "2" -> listarFilmes();
//                case "3" -> buscarFilmePorId();
//                case "4" -> editarFilme();
//                case "5" -> removerFilme();
//                case "6" -> verFavoritos();
//                case "7" -> adicionarFavoritos();
//                case "8" -> removerFavorito();
//                case "0" -> {
//                    System.out.println("Encerrando o CineLog");
//                    sc.close();
//                    return;
//                }
//                default -> System.out.println("Opção inválida. Escolha uma opção de 0 a 8.");
//            }
//        }
//    }
//
//    private void exibirMenu() {
//        System.out.println("\n***CineLog***");
//        System.out.println("Menu Principal");
//        System.out.println("[1] - Cadastrar filme");
//        System.out.println("[2] - Listar filmes");
//        System.out.println("[3] - Buscar filme por id");
//        System.out.println("[4] - Editar filme");
//        System.out.println("[5] - Remover filme");
//        System.out.println("Favoritos");
//        System.out.println("[6] - Ver favoritos");
//        System.out.println("[7] - Adicionar favoritos");
//        System.out.println("[8] - Remover favoritos");
//        System.out.println("[0] - Encerrar");
//        System.out.println("Escolha uma opção: ");
//    }
//
//    private void cadastrarFilme() {
//        System.out.println("\n*** Cadastrar Filme ***");
//        String titulo = lerTextoObrigatorio("Título: ");
//        String diretor = lerTextoObrigatorio("Diretor: ");
//        int anoDeLancamento = lerInteiro();
//        String genero = lerTextoOpcional("Gênero: ");
//        double nota = lerNota("Nota: ");
//
//        Filme novoFilme = new Filme(titulo, diretor, anoDeLancamento, genero, nota);
//        Filme salvo = repositorio.salvar(novoFilme);
//        System.out.println("Filme cadastrado com sucesso!" + salvo.getId());
//    }
//
//    private void listarFilmes() {
//        System.out.println("\n*** Catálogo de Filmes ***");
//        List<Filme> filmes = repositorio.listarTodos();
//        if (filmes.isEmpty()) {
//            System.out.println("Nenhum filme cadastrado.");
//            return;
//        }
//        for (Filme filme : filmes) {
//            System.out.println(filme);
//        }
//    }
//
//    private void buscarFilmePorId() {
//        System.out.println("***Buscar Filme por Id***");
//        Long id = lerLong("Informe o ID do filme: ");
//        Filme filme = repositorio.buscarPorId(id);
//        if (filme == null) {
//            System.out.println("Erro: filme com ID" + id + " não encontrado");
//        } else {
//            System.out.println(filme);
//        }
//    }
//
//    private void editarFilme() {
//        System.out.println("***Editar Filme ***");
//        Long id = lerLong("Informe o ID do filme para editar: ");
//        Filme filme = repositorio.buscarPorId(id);
//        if (filme == null) {
//            System.out.println("Erro: Filme com ID" + id + " não encontrado");
//            return;
//        }
//        System.out.println("Deixe em branco e pressione Enter para manter o valor atual.");
//        String titulo = lerTextoOpcional("Título [" + filme.getTitulo() + "]: ");
//        if (!titulo.isEmpty()) {
//            filme.setTitulo(titulo);
//        }
//
//        String diretor = lerTextoOpcional("Gênero [" + filme.getGenero() + "]: ");
//        if (!diretor.isEmpty()) {
//            filme.setDiretor(diretor);
//        }
//
//        while (true) {
//            System.out.println("Ano de lançamento [" + filme.getAnoDeLancamento() + "]: ");
//            String anoEntrada = sc.nextLine().trim();
//            if (anoEntrada.isEmpty()) break;
//            try {
//                filme.setAnoDeLancamento(Integer.parseInt(anoEntrada));
//                break;
//            } catch (NumberFormatException e) {
//                System.out.println("Ano inváido. Digite um número inteiro ou deixe em branco");
//            }
//        }
//
//        String genero = lerTextoOpcional("Gênero [" + filme.getGenero() + "]: ");
//        if (!genero.isEmpty()) {
//            filme.setGenero(genero);
//        }
//
//        while (true) {
//            System.out.println("Nota [" + filme.getNota() + "]: ");
//            String notaEntrada = sc.nextLine().trim();
//            if (notaEntrada.isEmpty()) break;
//            try {
//                double novaNota = Double.parseDouble(notaEntrada);
//                if (novaNota >= 0.0 && novaNota <= 10.0) {
//                    filme.setNota(novaNota);
//                    break;
//                }
//                System.out.println("A nota deve estar entre 0.0 e 10.0");
//            } catch (NumberFormatException e) {
//                System.out.println("Nota inválida. Digite um valor decimal");
//            }
//        }
//        repositorio.atualizar(filme);
//        System.out.println("Filme atualizado com sucesso!");
//    }
//
//    private void removerFilme() {
//        System.out.println("***Remover Filme ***");
//        Long id = lerLong("Informe o ID do filme para remover: ");
//        Filme filme = repositorio.buscarPorId(id);
//
//        if (filme == null) {
//            System.out.println("Erro: Filme com ID" + id + " não encontrado");
//            return;
//        }
//        System.out.println("Filme selecionado: " + filme);
//        System.out.print("Tem certeza que deseja remover? (S/N): ");
//        String confirmacao = sc.nextLine().trim();
//
//        if (confirmacao.equalsIgnoreCase("S")) {
//            repositorio.remover(id);
//            servicoFavorito.removerFavorito(id);
//            System.out.println("Filme removido com sucesso!");
//        } else {
//            System.out.println("Erro ao remover filme.");
//        }
//    }
//
//    private void verFavoritos() {
//        System.out.println("\n*** Filmes Favoritos ***");
//        List<filme> favoritos = servicoFavorito.listarFavoritos();
//        if (favoritos == null) {
//            System.out.println("Nenhum favorito adicionado ainda.");
//            return;
//        }
//        for (Filme filme : favoritos) {
//            System.out.println(filme);
//        }
//    }
//
//    private void adicionarFavorito() {
//        System.out.println("\n***Adicionando Favoritos ***");
//        System.out.print("Informe um ou mais IDs separados por vírgula (Ex: 1, 3, 7");
//
//        if (entrada.isEmpty()) {
//            System.out.println("Nenhum id encontrado");
//            return;
//        }
//        String[] partes = entrada.split(",");
//        for (String parte : partes) {
//            String idTexto = parte.trim();
//            if (idTexto.isEmpty()) continue;
//
//            try {
//                Long id = Long.parseLong(idTexto);
//                boolean adicionado = servicoFavorito = servicoFavorito.adicionarFavorito(id);
//                if (adicionado) {
//                    System.out.println("Favorito adicionado com sucesso!");
//                } else {
//                    System.out.println("Aviso: ID" + id + "não existe no catálogo ou já está nos favoritos")
//                }
//            } catch (NumberFormatException e) {
//                System.out.println("Aviso: " + idTexto + "não é um ID válido.");
//            }
//
//        }
//    }
//
//    private String lerTextoObrigatorio(String mensagem) {
//        while (true) {
//            System.out.println(mensagem);
//            String entrada = sc.nextLine().trim();
//            if (entrada.isEmpty()) {
//                break;
//                System.out.println("Este campo é obrigatório");
//            } else if (entrada.contains(";")) {
//                System.out.println("O caractere ';' não é permitido");
//            } else {
//                return entrada;
//            }
//        }
//    }
//
//    private String lerTextoOpcional(String mensagem) {
//        while (true) {
//            System.out.print(mensagem);
//            String entrada = sc.nextLine().trim();
//            if (entrada.contains(";")) {
//                System.out.println("O caractere ';' não é permitido");
//            } else {
//                return entrada;
//            }
//        }
//    }
//
//    private int lerInteiro() {
//        while (true) {
//            System.out.print("Ano de lançamento: ");
//            try{
//                return Integer.parseInt(sc.nextLine().trim());
//            } catch (NumberFormatException e) {
//                System.out.println("Valor inválido. Digite um número inteiro.");
//            }
//        }
//    }
//
//    private int lerLong(String mensagem) {
//        while (true) {
//            System.out.print(mensagem);
//            try {
//                return Long.parseLong(sc.nextLine().trim());
//            } catch (NumberFormatException e){
//                System.out.println("Entrada inválida. Digite um ID válido");
//            }
//        }
//    }
//    private double lerDouble(String mensagem) {
//        while (true) {
//            System.out.print(mensagem);
//            try {
//                double nota = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
//                if(nota >= 0.0 && nota <= 10.0){
//                    return nota;
//                }
//                System.out.println("A nota deve estar entre 0.0 e 10.0");
//            } catch (NumberFormatException e) {
//                System.out.println("Valor inválido. Digite uma nota decimal");
//            }
//        }
//    }
//}
