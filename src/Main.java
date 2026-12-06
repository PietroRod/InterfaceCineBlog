public class Main{
    public static void main(String[] args) {
        MovieRepository repo = new MovieRepository();
        Movie filme = new Movie("Shrek 2", "James Bonde", 2019, 9.1);
        Movie filme1 = new Movie("Shrek 3", "James Bonde", 2020, 8.9);
//        filme.addGenero();

        repo.addMovies(filme);
        repo.addMovies(filme1);

        Favorites favoritos = new Favorites(repo);
        favoritos.addFavorites(1);
    }
}
