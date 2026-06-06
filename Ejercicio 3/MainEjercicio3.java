public class MainEjercicio3 {

    public static void main(String[] args) {
        GestorPuente puente = new GestorPuente();
        new VehiculoNorte(puente).start();
        new VehiculoNorte(puente).start();
        new VehiculoNorte(puente).start();
        new VehiculoSur(puente).start();
        new Ambulancia(puente).start();
    }
}