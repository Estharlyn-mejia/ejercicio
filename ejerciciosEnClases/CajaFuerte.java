package ejerciciosEnClases;

public class CajaFuerte {
    private int saldoInicial = 50000;
    
    public synchronized boolean Retirar(int transaccion, String cajero){
        
        if(transaccion <= saldoInicial){
            System.out.println(cajero + "intentado retirar: $" + transaccion);
            saldoInicial -= transaccion;
            System.out.println(cajero + " intento retirar " + transaccion + " Retiro del monto exitoso. ");
            System.out.println();
            return true;
        }
        else{
            System.out.println("Cajero: " + cajero + " intento retirar " + transaccion + " Pero no hay fondos.");
            return false;
        }
    }


    public double getSaldoInicial(){
        return saldoInicial;
    }
}
