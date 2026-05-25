public class Episodio {
    private String titulo;
    private int tempoDuracao;

    public Episodio() {
    }

    public Episodio(String titulo, int tempoDuracao) {
        this.titulo = titulo;
        this.tempoDuracao = tempoDuracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTempoDuracao() {
        return tempoDuracao;
    }

    public void setTempoDuracao(int tempoDuracao) {
        this.tempoDuracao = tempoDuracao;
    }

    @Override
    public String toString() {
        return "Episodio{" +
                "titulo='" + titulo + '\'' +
                ", tempoDuracao=" + tempoDuracao +
                '}';
    }

}
