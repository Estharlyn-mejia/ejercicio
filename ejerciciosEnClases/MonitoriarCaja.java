package ejerciciosEnClases;

public class MonitoriarCaja extends Thread{
    private CajaFuerte cajaFuerte;

    public MonitoriarCaja (CajaFuerte cajaFuerte){
        this.cajaFuerte = cajaFuerte;
        setDaemon(true);
    }

    @Override
    public void run(){
        while(true){
            System.out.println("Monitor: Saldo Actual de la caja fuerte: $"+ cajaFuerte.getSaldoInicial());
            System.out.println();
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                break;
            }
        }
    }
}
