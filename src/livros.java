public class livros {

    public String titulo;
    public String corcapa;
    public String autor;

    public livros(String titulo, String corcapa, String autor) {
        this.titulo = titulo;
        this.corcapa = corcapa;
        this.autor = autor;
    }

    public String ler(){
return "lendo";
    }

    @Override
    public String toString() {
        return "livros{" +
                "titulo='" + titulo + '\'' +
                ", corcapa='" + corcapa + '\'' +
                ", autor='" + autor + '\'' +
                '}';
    }
}
