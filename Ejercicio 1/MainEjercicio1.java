public class MainEjercicio1 {

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(1000);
        HiloIngreso ingreso = new HiloIngreso(cuenta);
        HiloExtraccion extraccion = new HiloExtraccion(cuenta);
        ingreso.setName("Ingreso:");
        extraccion.setName("Extraccion:");
        ingreso.start();
        extraccion.start();
    }
} 
    
