public class corredor extends deportistas {
    private double distancia;
    private double tiempo;

    public corredor() {
    }

    public corredor(String nombre, int edad, String pais, int horas_entrenamiento, double distancia, double tiempo) {
        super(nombre, edad, pais, horas_entrenamiento);
        this.distancia = distancia;
        this.tiempo = tiempo;
    }

    public double getTiempo() {
        return tiempo;
    }

    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    @Override
    public String toString() {
        return "corredor{" +
                "distancia=" + distancia +
                ", tiempo=" + tiempo +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", horas_entrenamiento=" + horas_entrenamiento +
                '}';
    }
    public double calcularVelocidad(){
        return this.distancia / this.tiempo;
    }

    @Override
    public double calcularRendimiento() {

        double velocidad = calcularVelocidad();

        return velocidad*horas_entrenamiento;
    }

    public void mostrarDetalles(){
        System.out.println("Distancia"+distancia);
        System.out.println("Tiempo"+tiempo);
    }

}
