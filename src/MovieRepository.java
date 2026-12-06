import java.util.HashMap;

public class MovieRepository {
    private HashMap<Long, Movie> movies = new HashMap<>();
    private long nextID = 1;

    public Movie addMovies(Movie movie){
        movie.setId(this.nextID);
        movies.put(nextID, movie);
        IO.println(movies.values());
        this.nextID++;

        IO.println("Filme: " + movie.getTitulo() + " adicionado com sucesso!");

        return movie;
    }

    public String existsById(long id) {
        if(movies.containsKey(id)){
            return "O ID está na lista!";
        }else{
            return "O ID não está na lista!";
        }
    }
}
