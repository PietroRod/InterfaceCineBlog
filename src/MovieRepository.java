import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MovieRepository {
    private HashMap<Long, Movie> movies = new HashMap<>();
    private long nextID = 0;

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

        for(long id = 0; id < nextID; id++){
            if(movies.containsKey(id)){
                lista.add(movies.get(id));
            }
        }
        return lista;
    }
    public List<Movie> removeFilms(long id){
        List<Movie> lista = new ArrayList<>();
        movies.remove(id);
        for(long i = 0; i < nextID; i++){
            if(movies.containsKey(i)){
                lista.add(movies.get(i));
            }
        }

        return lista;
    }
}
