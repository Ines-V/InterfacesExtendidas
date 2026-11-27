public class Telefono implements Wifi,Bluetooth{
    //Constructor
    public Telefono() {
    }

    //Metodo conectar
    @Override
    public void conectar() {
        Wifi.super.conectar();
        System.out.println("Se ha conectado al Wifi");
        /*
        Si no se pone Wifi o Bluetooth el programa no se sabría al
        cual de los dos se quiere conectar, por lo tanto, daría error.
        */
    }
}
