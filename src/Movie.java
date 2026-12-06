import java.util.Scanner;

public class Movie {
    private long id;
    private String titulo;
    private String diretor;
    private int anoLacamento;
    private Generos genero;
    private double nota;

    public Movie(String titulo, String diretor, int ano, double nota){
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoLacamento = ano;
        this.nota = nota;
    }

    public void addGenero(){
        Scanner leitor = new Scanner(System.in);
        IO.println("Qual o genero do filme ?");

        for(int i = 0; i < Generos.values().length; i++){
            System.out.println((i+1) + "- " + Generos.values()[i]);
        }

        IO.print("Escolha uma das opcoes acima: ");
        int valor = leitor.nextInt();
        leitor.nextLine();

        setGenero(Generos.values()[valor-1]);

        leitor.close();
    }

    @Override
    public String toString() {
        return "|ID: " + this.id + " |Titulo: " + this.titulo + " |Diretor: " + this.diretor +
                " |Ano: " + this.anoLacamento + " |Genero: " + this.genero + " |Nota: " + this.nota;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public Generos getGenero() {
        return genero;
    }

    public void setGenero(Generos genero) {
        this.genero = genero;
    }

    public int getAnoLacamento() {
        return anoLacamento;
    }

    public void setAnoLacamento(int anoLacamento) {
        this.anoLacamento = anoLacamento;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


}