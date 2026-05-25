public class ServiceEpisodio {
    public void menu(Serie serie) {
        int opc = 0;
        do {
            IO.println("MENU EPISODIO");
            IO.println("1 - adicionar");
            IO.println("2 - remover");
            IO.println("3 - editar");
            IO.println("4 - listar");
            IO.println("0 - voltar");
            opc = Integer.parseInt(IO.readln("Informe a opcao: "));

            switch (opc) {
                case 1:
                    this.adicionar(serie);
                    break;
                case 2:
                    this.remover(serie);
                    break;
                case 3:
                    this.editar(serie);
                    break;
                case 4:
                    this.listar(serie);
                    break;
                case 0:
                    IO.println("voltando ao menu anterior..");
                    break;
                default:
                    IO.println("opcao invalida");
                    break;
            }
        }while (opc != 0);
    }

    public void adicionar(Serie serie) {
        String titulo = IO.readln("titulo: ");
        int tempoDuracao = Integer.parseInt(IO.readln("tempo de duracao: "));

        Episodio episodio = new Episodio(titulo,tempoDuracao);
        serie.getEpisodios().add(episodio);

    }
    public void listar(Serie serie) {
        for (int i = 0; i < serie.getEpisodios().size(); i++) {
            IO.println("Indice: " + i);
            IO.println(serie.getEpisodios().get(i).toString());
        }
    }
    public void remover(Serie serie) {
        this.listar(serie);
        int index = Integer.parseInt(IO.readln("Indice desejado; "));
        serie.getEpisodios().remove(index);
    }
    public void editar(Serie serie) {
        this.listar(serie);
        int index = Integer.parseInt(IO.readln("Indice desejado; "));
        serie.getEpisodios().get(index).setTitulo(IO.readln("Titulo do episodio: "));
        serie.getEpisodios().get(index).setTempoDuracao(Integer.parseInt(IO.readln("Tempo do episodio: ")));
    }
}
