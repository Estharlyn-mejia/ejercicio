package ejerciciosEnClases;

public class Main {
    public static void main(String []args){
        CajaFuerte cajaFuerte = new CajaFuerte();
        Cajero cajero1 = new Cajero("Cajero 1: ", cajaFuerte);
        Cajero cajero2 = new Cajero("Cajero 2: ", cajaFuerte);
        Cajero cajero3 = new Cajero("Cajero 3: ", cajaFuerte);

        MonitoriarCaja monitor = new MonitoriarCaja(cajaFuerte);
        monitor.start();

        cajero1.start();
        cajero2.start();
        cajero3.start();

        try{
            cajero1.join();
            cajero2.join();
            cajero3.join();
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("\n Resumen: ");
        System.out.println(cajero1.getName() + " realizado " + " Transacion: " + cajero1.getTransaccion());
        System.out.println(cajero2.getName() + " realizado " + " Transacion: " + cajero2.getTransaccion());
        System.out.println(cajero3.getName() + " realizado " + " Transacion: " + cajero3.getTransaccion());
        System.out.println("Saldo final en la Caja fuerte: " + cajaFuerte.getSaldoInicial());
    }
}
