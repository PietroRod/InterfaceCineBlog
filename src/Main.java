public class Main{
    public static void main(String[] args) {
        MovieRepository repository = new MovieRepository();
        Favorites favorites = new Favorites(repository);
        MenuHandler menu = new MenuHandler(repository, favorites);

        menu.start();
    }
}
