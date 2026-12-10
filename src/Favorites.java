import java.util.*;

public class Favorites{
    private List<Movie> favoritesID = new ArrayList<>();;
    private final MovieRepository repository;
    private final Scanner leitor = new Scanner(System.in);
    private Set<Long> index = new HashSet<>();

    public Favorites(MovieRepository repository) {
        this.repository = repository;
    }

    public void addFavorites(Movie movie, long id){
        if(index.contains(id)){
            IO.println("O filme ja está favoritado!");
        }else{
            favoritesID.add(movie);
            index.add(id);
            IO.println("Filme adicionado aos favoritos com sucesso!");
        }
    }
    public void removeFavorites(long id){
        if(index.contains(id)){
            for(int i = 0; i < favoritesID.size(); i++){
                if(favoritesID.get(i).getId() == id){
                    favoritesID.remove(i);
                    break;
                }
            }
            index.remove(id);
            IO.println("ID - " + id + " removido com sucesso!");
        }else{
            IO.println("O ID nao esta favoritado, não é possível remove-lo!");
        }
    }
    public List<Movie> getFavorites(){
        if(favoritesID != null){
            for(int i = 0; i < favoritesID.size(); i++){
                favoritesID.get(i);
            }
            return favoritesID;
        }else{
            IO.println("Nenhum filme encontrado!");
            return null;
        }
    }
}