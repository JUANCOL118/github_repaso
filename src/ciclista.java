public class ciclista extends deportistas {
    private double distancia;
    private double tiempo;
    private double desnivel;

    public ciclista() {
    }

    public ciclista(String nombre, int edad, String pais, int horas_entrenamiento, double distancia, double tiempo, double desnivel) {
        super(nombre, edad, pais, horas_entrenamiento);
        this.distancia = distancia;
        this.tiempo = tiempo;
        this.desnivel = desnivel;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getTiempo() {
        return tiempo;
    }

    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }

    public double getDesnivel() {
        return desnivel;
    }

    public void setDesnivel(double desnivel) {
        this.desnivel = desnivel;
    }

    @Override
    public String toString() {
        return "ciclista{" +
                "distancia=" + distancia +
                ", tiempo=" + tiempo +
                ", desnivel=" + desnivel +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", horas_entrenamiento=" + horas_entrenamiento +
                '}';
    }
    public double CalcularVelociad (){
        return  distancia/tiempo;
    }

    @Override
    public double calcularRendimiento() {
        double velociad= calcularRendimiento();
        return velociad*horas_entrenamiento;
    }
    public void mostrardetalles(){
        System.out.println("Distancia"+distancia);
        System.out.println("Tiempo"+tiempo);
        System.out.println("Desnivel"+desnivel);
    }
}
