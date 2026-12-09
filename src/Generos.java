public enum Generos {
    ACAO("Acão"),
    COMEDIA("Comédia"),
    DRAMA("Drama"),
    ROMANCE("Romance"),
    TERROR("Terror"),
    SUSPENSE("Suspense"),
    FANTASIA("Fantasia"),
    MISTERIO("Misterio"),
    ANIMACAO("Animacao");

    private final String nome;

    Generos(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
