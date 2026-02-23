package ejerciciosEnClases;

public class ejemplo {
    /*import java.util.Random;

class Boveda {
    private int saldo = 50000;

    public synchronized boolean retirar(int monto, String cajero) {
        if (saldo >= monto) {
            System.out.println(cajero + " intentando retirar $" + monto);
            saldo -= monto;
            System.out.println("✔ " + cajero + " retiro $" + monto + " | Saldo restante: $" + saldo);
            return true;
        } else {
            System.out.println("✖ " + cajero + " intento retirar $" + monto + " pero NO hay fondos suficientes");
            return false;
        }
    }

    public int getSaldo() {
        return saldo;
    }
}

class Cajero extends Thread {
    private Boveda boveda;
    private Random random = new Random();
    private int transacciones = 0;

    public Cajero(String nombre, Boveda boveda) {
        super(nombre);
        this.boveda = boveda;
    }

    public int getTransacciones() {
        return transacciones;
    }

    @Override
    public void run() {
        int clientes = random.nextInt(3) + 3; // 3 a 5 clientes

        for (int i = 0; i < clientes; i++) {
            int monto = (random.nextInt(4) + 1) * 500; // 500 a 2000

            if (boveda.retirar(monto, getName())) {
                transacciones++;
            }

            try {
                Thread.sleep((random.nextInt(3) + 1) * 1000); // 1 a 3 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("🧾 " + getName() + " termino. Transacciones realizadas: " + transacciones);
    }
}

class MonitorBoveda extends Thread {
    private Boveda boveda;

    public MonitorBoveda(Boveda boveda) {
        this.boveda = boveda;
        setDaemon(true); // Hilo demonio
    }

    @Override
    public void run() {
        while (true) {
            System.out.println(" [Monitor] Saldo actual de la bóveda: $" + boveda.getSaldo());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class BancoSimulacion {
    public static void main(String[] args) {

        Boveda boveda = new Boveda();

        Cajero cajero1 = new Cajero("Cajero 1", boveda);
        Cajero cajero2 = new Cajero("Cajero 2", boveda);
        Cajero cajero3 = new Cajero("Cajero 3", boveda);

        MonitorBoveda monitor = new MonitorBoveda(boveda);
        monitor.start(); // Inicia el demonio

        cajero1.start();
        cajero2.start();
        cajero3.start();

        try {
            cajero1.join();
            cajero2.join();
            cajero3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n📊 RESUMEN FINAL");
        System.out.println(cajero1.getName() + " realizo " + cajero1.getTransacciones() + " transacciones");
        System.out.println(cajero2.getName() + " realizo " + cajero2.getTransacciones() + " transacciones");
        System.out.println(cajero3.getName() + " realizo " + cajero3.getTransacciones() + " transacciones");
        System.out.println("💰 Saldo final en la bóveda: $" + boveda.getSaldo());
    }
} */
}
