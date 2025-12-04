public class Satelite {
    private double meridiano;
    private double paralelo;
    private double distancia_tierra;

    Satelite(double m, double p, double d) {
        meridiano = m;
        paralelo = p;
        distancia_tierra = d;
    }

    Satelite() {
        meridiano = paralelo = distancia_tierra = 0;
    }

    public void setPosicion(double m, double p, double d) {
        meridiano = m;
        paralelo = p;
        distancia_tierra = d;
    }

    public void printPosicion() {
        System.out.println("El satélite se encuentra en el paralelo" +
                paralelo + "Meridiano" +
                meridiano + "a una distancia de la tierra de" +
                distancia_tierra + "Kilómetros");
    }


    public void variaAltura(double desplazamiento){

        distancia_tierra = distancia_tierra + desplazamiento;

    }
    public boolean enOrbital(){
        if(distancia_tierra>0){
            return true;
        }
        return false;
    }

    public void variaPosicion(double variap, double variam){
        this.meridiano = this.meridiano + variap;
        this.paralelo = this.paralelo + variam;
    }












}
