import java.sql.Array;
import java.util.ArrayList;

public class ServiceSerie {
    private ArrayList<Serie> series = new ArrayList<>();
    private ServiceEpisodio serviceEpisodio = new ServiceEpisodio();

    public ServiceSerie() {
    }

    public ServiceSerie(ArrayList<Serie> series, ServiceEpisodio serviceEpisodio) {
        this.series = series;
        this.serviceEpisodio = serviceEpisodio;
    }

    public ServiceSerie(ArrayList<Serie> series) {
        this.series = series;
    }

    public void menu() {
        int opc = 0;
        do {
            IO.println("MENU SÉRIE");
            IO.println("1 - adicionar");
            IO.println("2 - remover");
            IO.println("3 - editar");
            IO.println("4 - listar");
            IO.println("0 - sair");
            opc = Integer.parseInt(IO.readln("Informe a opcao: "));

            switch (opc) {
                case 1:
                    this.adicionar();
                    break;
                case 2:
                    this.remover();
                    break;
                case 3:
                    this.editar();
                    break;
                case 4:
                    this.listar();
                    break;
                case 0:
                    IO.println("saindo do sistema..");
                    break;
                default:
                    IO.println("opcao invalida");
                    break;
            }
        }while (opc != 0);
    }

    public void adicionar() {
        String titulo = IO.readln("titulo: ");
        String pais = IO.readln("país: ");

        Serie serie = new Serie(titulo, pais);
        this.serviceEpisodio.menu(serie);
        this.series.add(serie);


    }
    public void listar() {
        for (int i = 0; i < this.series.size(); i++) {
            IO.println("Indice: " + i);
            IO.println(this.series.get(i).toString());
        }
    }

    public void remover() {
        this.listar();
        int index = Integer.parseInt(IO.readln("Indice desejado; "));
        this.series.remove(index);

    }
    public void editar() {
        this.listar();
        int index = Integer.parseInt(IO.readln("Indice desejado; "));
        this.series.get(index).setTitulo(IO.readln("Titulo: "));
        this.series.get(index).setPais(IO.readln("País: "));
        this.serviceEpisodio.menu(this.series.get(index));

    }
}
