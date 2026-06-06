public class HiloExtraccion extends Thread {

    private Cuenta cuenta;

    public HiloExtraccion(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        for(int i=1; i<=3; i++) {
            cuenta.extraer(150);
            try {
                sleep(1500);
            } 
            catch(Exception e){}
        }
    }
} 
    
