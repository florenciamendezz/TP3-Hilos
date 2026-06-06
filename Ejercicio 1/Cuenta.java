public class Cuenta {

    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized void ingresar(double monto) {
            saldo += monto;
            System.out.println(Thread.currentThread().getName() + " ingresó $" + monto + " | Saldo: $" + saldo);
            notifyAll();
    }

    public synchronized void extraer(double monto) {
        while (saldo < monto) {
            System.out.println(Thread.currentThread().getName() + " esperando saldo... (actual: $" + saldo + ")");
            try {
                wait();
            } 
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    saldo -= monto;
    System.out.println(Thread.currentThread().getName() + " extrajo $" + monto + " | Saldo: $" + saldo);
    }

}
