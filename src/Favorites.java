import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Favorites{
    private Set<Long> favoritesID = new LinkedHashSet<>();;
    private final MovieRepository repository;

    public Favorites(MovieRepository repository) {
        this.repository = repository;
    }
    public void addFavorites(long id){
        if(repository.existsById(id)){
            IO.println("ID encontrado!");
            if(favoritesID.contains(id)){
                IO.println("O filme ja está favoritado!");
            }else{
                favoritesID.add(id);
                IO.println("Filme adicionado aos favoritos com sucesso!");
            }
        }else{
            IO.println("O ID nao esta na lista!");
        }
    }
    public void removeFavorites(long id){
        if(favoritesID.contains(id)){
            favoritesID.remove(id);
            IO.println("ID - " + id + " removido com sucesso!");
        }else{
            IO.println("O ID nao esta favoritado, não é possível remove-lo!");
        }
    }
    public void getFavorites(){
        for(long filmes : favoritesID){
            IO.println("ID filme - " + filmes);
        }
    }
}
