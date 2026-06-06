public class VehiculoSur extends Thread {

    private GestorPuente puente;

    public VehiculoSur(GestorPuente puente){
        this.puente = puente;
    }

    @Override
    public void run(){
        try{
            puente.entrarSur();
            sleep(2000);
            puente.salirPuente();
        }
        catch(Exception e){}
    }
}