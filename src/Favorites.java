import java.util.Set;

public class Favorites{
    private Set<Long> favoritesID;
    private final MovieRepository repository;

    public Favorites(MovieRepository repository) {
        this.repository = repository;
        this.favoritesID = null;
    }
    public void addFavorites(long id){
        IO.println(repository.existsById(id));
        if(favoritesID.contains(id)){
            IO.println("O filme ja está favoritado!");
        }else{
            favoritesID.add(id);
            IO.println("Filme adicionado aos favoritos com sucesso!");
        }
    }
}
