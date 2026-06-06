public class MainEjercicio2 {

    public static void main(String[] args) {
        Tren tren = new Tren();
        for(int i=1; i<=50; i++) {
            Pasajero p = new Pasajero(tren, i);
            p.start();
        }
    }
}
