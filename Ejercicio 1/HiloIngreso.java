public class HiloIngreso extends Thread {

    private Cuenta cuenta;

    public HiloIngreso(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        for(int i=1; i<=5; i++) {
            cuenta.ingresar(100);
            try {
                sleep(1000);
            } 
            catch(Exception e){}
        }
    }
}