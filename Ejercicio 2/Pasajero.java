public class Pasajero extends Thread {

    private Tren tren;
    private int id;

    public Pasajero(Tren tren, int id) {
        this.tren = tren;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            tren.subir(id);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}
