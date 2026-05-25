import java.util.ArrayList;

public class Serie {
    private String titulo;
    private String pais;
    private ArrayList<Episodio> episodios = new ArrayList<>();

    public Serie() {
    }

    public Serie(String titulo, String pais) {
        this.titulo = titulo;
        this.pais = pais;
    }

    public Serie(String titulo, String pais, ArrayList<Episodio> episodios) {
        this.titulo = titulo;
        this.pais = pais;
        this.episodios = episodios;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public ArrayList<Episodio> getEpisodios() {
        return episodios;
    }

    public void setEpisodios(ArrayList<Episodio> episodios) {
        this.episodios = episodios;
    }

    @Override
    public String toString() {
        return "Serie{" +
                "titulo='" + titulo + '\'' +
                ", pais='" + pais + '\'' +
                ", episodios=" + episodios +
                '}';
    }
}
