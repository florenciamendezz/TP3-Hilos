public class VehiculoNorte extends Thread {

    private GestorPuente puente;

    public VehiculoNorte(GestorPuente puente){
        this.puente = puente;
    }

    @Override
    public void run(){
        try{
            puente.entrarNorte();
            sleep(2000);
            puente.salirPuente();
        }
        catch(Exception e){}
    }
}
