public class Ambulancia extends Thread {

    private GestorPuente puente;

    public Ambulancia(GestorPuente puente){
        this.puente = puente;
    }

    @Override
    public void run(){
        try{
            puente.entrarAmbulancia();
            sleep(1000);
            puente.salirPuente();
        }
        catch(Exception e){}
    }
}