package ejerciciosEnClases;
import java.util.Random;

public class Cajero extends Thread{
    private CajaFuerte cajaFuerte;
    private Random rd = new Random();
    private int transaccion = 0;

    public Cajero(String nombre, CajaFuerte cajaFuerte){
        super(nombre);
        this.cajaFuerte = cajaFuerte;
    }


    public int getTransaccion(){
        return transaccion;
    }

    @Override 
    public void run(){
        int clientes = rd.nextInt(3) + 3;
        for(int i = 0; i < clientes; i++){
            int monto = (rd.nextInt(4) + 1) * 500;
            if(cajaFuerte.Retirar(monto, getName())){
                transaccion++;
            }
            try {
                Thread.sleep((rd.nextInt(3)+ 1)* 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
                // TODO: handle exception
            }
        }
        System.out.println(getName() + " termino... Transaccion realizada: " + transaccion);
    }
}
