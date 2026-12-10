import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuHandler{
    private Scanner leitor = new Scanner(System.in);

    private final MovieRepository Repositorio;
    private final Favorites Favoritos;
//    private final Movie Filme = new Movie();

    public MenuHandler(MovieRepository repo, Favorites fav){
        this.Repositorio = repo;
        this.Favoritos = fav;
    }

    public void start(){
        int opcao = -1;

        while(opcao != 0){
            IO.println("=== MENU HANDLER ===\n" +
                    "1- Cadastrar filme\n" +
                    "2- Listar filmes\n" +
                    "3- Buscar filme\n" +
                    "4- Editar filme\n" +
                    "5- Remover filme\n" +
                    "6- Adicionar favoritos\n" +
                    "7- Ver favoritos\n" +
                    "8- Remover favoritos\n" +
                    "0- Sair\n");

            IO.println("Digite a sua opcao");
            IO.print("- ");
            opcao = Integer.parseInt(leitor.nextLine().trim());
            switch(opcao){
                case 1 -> addFilm();
                case 2 -> listFilms();
                case 3 -> searchFilms();
                case 4 -> editFilm();
                case 5 -> removeFilm();
                case 6 -> addFavorites();
                case 7 -> getFavorites();
                case 8 -> removeFavorites();
                case 0 -> System.exit(0);
            }
        }
    }
    private void addFilm(){
        Movie film = new Movie();

        IO.println("Qual nome do filme ?");
        IO.print("- ");
        String title = leitor.nextLine();
        film.setTitulo(title);

        IO.println("Qual nome do diretor do filme ?");
        IO.print("- ");
        String director = leitor.nextLine();
        film.setDiretor(director);

        addGener(film);

        IO.println("Qual ano de lancamento do filme ?");
        IO.print("- ");
        int year = Integer.parseInt(leitor.nextLine());
        film.setAnoLacamento(year);

        IO.println("Qual a nota IMDB do filme ?");
        IO.print("- ");
        double nota = Double.parseDouble(leitor.nextLine());
        film.setNota(nota);

        this.Repositorio.addMovies(film);

        IO.println("===========================================================================\n" +
                film.getTitulo() + " ADICIONADO COM SUCESSO! Voltando para o menu..." +
                "\n===========================================================================");
    }
    private void addGener(Movie film){
        IO.println("Escolha o genero do filme ?");
        for(int i = 0; i < Generos.values().length; i++){
            IO.println((i+1) + "- " + Generos.values()[i]);
        }

        IO.print("- ");
        int opcao = Integer.parseInt(leitor.nextLine());
        film.setGenero(Generos.values()[opcao-1]);
    }
    private void listFilms(){
        List<Movie> filmes = Repositorio.getFilms();
        if(filmes.isEmpty()){
            IO.println("Nenhum filme cadastrado.");
            return;
        }

        for(Movie filme : filmes){
            IO.println(filme);
        }
        IO.println("");
    }
    private void searchFilms(){
        IO.println("Informe o ID do filme que deseja buscar: ");
        IO.print("- ");
        long id = Long.parseLong(leitor.nextLine());
        if(Repositorio.existsById(id)){
            for(Movie filme : Repositorio.getFilms()){
                if(filme.getId() == id){
                    IO.println("Filme - " + filme);
                }
            }
        }else{
            IO.println("O filme que está procurando, não existe!");
        }
    }
    private void editFilm(){
        IO.println("Informe o ID do filme que deseja editar: ");
        IO.print("- ");
        long id = Long.parseLong(leitor.nextLine());

        Movie film = null;
        for(Movie filme : Repositorio.getFilms()){
            if(filme.getId() == id){
                film = filme;
            }
        }

        if(film == null){
            IO.println("O filme que está procurando, não existe!");
            return;
        }

        IO.println(film);
        IO.println("O que deseja alterar?\n" +
                "1- Titulo\n" +
                "2- Diretor\n" +
                "3- Ano de lancamento\n" +
                "4- Genero\n" +
                "5- Nota\n" +
                "0- Cancelar");
        IO.print("- ");
        int opcao = Integer.parseInt(leitor.nextLine().trim());

        switch(opcao){
            case 1 -> {
                IO.println("Qual o novo nome do filme ?");
                IO.print("- ");
                film.setTitulo(leitor.nextLine());
            }
            case 2 -> {
                IO.println("Qual o novo nome do diretor ?");
                IO.print("- ");
                film.setDiretor(leitor.nextLine());
            }
            case 3 -> {
                IO.println("Qual o novo ano de lancamento ?");
                IO.print("- ");
                film.setAnoLacamento(Integer.parseInt(leitor.nextLine()));
            }
            case 4 -> addGener(film);
            case 5 -> {
                IO.println("Qual a nova nota IMDB ?");
                IO.print("- ");
                film.setNota(Double.parseDouble(leitor.nextLine()));
            }
            case 0 -> {
                return;
            }
            default -> {
                IO.println("Opcao invalida!");
                return;
            }
        }

        IO.println("Filme atualizado com sucesso!");
        IO.println(film);
    }
    private void removeFilm(){
        IO.println("Informe o ID do filme que deseja remover: ");
        IO.print("- ");
        long id = Long.parseLong(leitor.nextLine());
        if(Repositorio.existsById(id)){
            List<Movie> filmes = Repositorio.removeFilms(id);
            IO.println("Filme removido com sucesso!");
        }else{
            IO.println("O filme que está procurando, não existe!");
        }
    }
    private void addFavorites(){
        IO.println("Informe o ID do filme que deseja adicionar aos favoritos: ");
        IO.print("- ");
        int id = Integer.parseInt(leitor.nextLine());
        if(Repositorio.existsById(id)){
            for(Movie filme : Repositorio.getFilms()){
                if(filme.getId() == id){
                    this.Favoritos.addFavorites(filme, id);
                }
            }
        }else{
            IO.println("O filme que está procurando, não existe!");
        }
    }
    private void removeFavorites(){
        IO.println("Informe o ID do filme que deseja adicionar aos favoritos: ");
        IO.print("- ");
        long id = Long.parseLong(leitor.nextLine());
        this.Favoritos.removeFavorites(id);
    }
    private void getFavorites(){
        List<Movie> filmes = this.Favoritos.getFavorites();
        for(int i = 0; i < filmes.size(); i++){
            IO.println(filmes.get(i));
        }
    }
}