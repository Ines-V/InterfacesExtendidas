public class Cancion implements Multimedia {
    String titulo;

    //Constructor
    public Cancion(String titulo) {
        this.titulo = titulo;
    }

    //Getters y Setter
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /*
    Metodos de Grabable y Reproducible.
    Porque la clase Cancion es un implemento de la interfaz Multimedia y Multimedia se extiende de las interfaces
    Grabable y Reproducible.
    */
    @Override
    public void grabar() {
        System.out.println("Grabando");
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo");
    }
}
