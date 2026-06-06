public class GestorPuente {

    private boolean ocupado = false;
    private int esperandoNorte = 0;
    private int esperandoSur = 0;
    private boolean ambulanciaEsperando = false;

    public synchronized void entrarNorte() throws InterruptedException {
        esperandoNorte++;
        while(ocupado || ambulanciaEsperando || esperandoSur > esperandoNorte){
            wait();
        }
        esperandoNorte--;
        ocupado = true;
        System.out.println("Vehículo entra desde NORTE");
    }

    public synchronized void entrarSur() throws InterruptedException {
        esperandoSur++;
        while(ocupado || ambulanciaEsperando || esperandoNorte > esperandoSur){
            wait();
        }
        esperandoSur--;
        ocupado = true;
        System.out.println("Vehículo entra desde SUR");
    }

    public synchronized void entrarAmbulancia() throws InterruptedException {
        ambulanciaEsperando = true;
        while(ocupado){
            wait();
        }
        ambulanciaEsperando = false;
        ocupado = true;
        System.out.println("AMBULANCIA ENTRA");
    }

    public synchronized void salirPuente(){
        ocupado = false;
        System.out.println("Vehículo sale del puente");
        notifyAll();
    }
}