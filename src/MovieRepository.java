import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MovieRepository {
    private HashMap<Long, Movie> movies = new HashMap<>();
    private long nextID = 1;

    public void addMovies(Movie movie){
        movie.setId(this.nextID);
        movies.put(nextID, movie);
        this.nextID++;

        IO.println("Filme: " + movie.getTitulo() + " adicionado com sucesso!");
    }

    public boolean existsById(long id) {
        if(movies.containsKey(id)){
            return true;
        }else{
            return false;
        }
    }
    public List<Movie> getFilms() {
        List<Movie> lista = new ArrayList<>();

        for(long id = 1; id < nextID; id++){
            if(movies.containsKey(id)){
                lista.add(movies.get(id));
            }
        }

        return lista;
    }
}
