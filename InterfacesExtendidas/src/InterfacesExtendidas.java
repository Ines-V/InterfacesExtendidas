public class InterfacesExtendidas {
    static void main(String[] args) {
        System.out.println("PARTE A");
        Cancion cancion=new Cancion("Hola");

        Reproducible r=cancion;
        Grabable g=cancion;
        Multimedia m=cancion;

        r.reproducir();
        g.grabar();
        m.grabar();
        m.reproducir();

        System.out.println("-----");

        System.out.println("PARTE B");
        Telefono telefono1=new Telefono();
        telefono1.conectar();
    }
}
