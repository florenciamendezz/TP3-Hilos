public class Tren {

    private int pasajeros = 0;
    private final int CAPACIDAD = 50;

    public synchronized void subir(int id) throws InterruptedException {
        pasajeros++;
        System.out.println("Pasajero " + id +" subió. Total = " + pasajeros);
        if(pasajeros == CAPACIDAD) {
            System.out.println("Tren completo. Puede salir.");
            notifyAll();
        }
        else {
            while(pasajeros < CAPACIDAD) {
                wait();
            }
        }
    }
}