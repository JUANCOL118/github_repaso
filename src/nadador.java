public class nadador extends deportistas{
    private double distacia;
    private double tiempo;
    private  String estilo;

    public nadador() {
    }

    public nadador(String nombre, int edad, String pais, int horas_entrenamiento, double distacia, double tiempo, String estilo) {
        super(nombre, edad, pais, horas_entrenamiento);
        this.distacia = distacia;
        this.tiempo = tiempo;
        this.estilo = estilo;
    }

    public double getDistacia() {
        return distacia;
    }

    public void setDistacia(double distacia) {
        this.distacia = distacia;
    }

    public double getTiempo() {
        return tiempo;
    }

    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    @Override
    public String toString() {
        return "nadador{" +
                "distacia=" + distacia +
                ", tiempo=" + tiempo +
                ", estilo='" + estilo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", horas_entrenamiento=" + horas_entrenamiento +
                '}';
    }
    public double calcularVelocidad(){
        double porcentaje;
        switch (estilo.toLowerCase()){
            case "libre":
                porcentaje = 0.10;
                break;
            case "espalda":
                porcentaje = 0.20;
                break;
            case "pecho":
                porcentaje = 0.06;
                break;
            case "mariposa":
                porcentaje = 0.12;
                break;
            default: porcentaje = 0;
        }
        return porcentaje;
    }

    public double calcularRendimientoBase(){
        return calcularVelocidad()*horas_entrenamiento;
    }
    @Override
    public double calcularRendimiento() {
        double bono = calcularRendimientoBase()*0.12;
        double rendimientoBase= calcularRendimientoBase();
        return rendimientoBase +bono;

    }

    public void mostrarDetalles(){
        System.out.println("Distancia"+distacia);
        System.out.println("Tiempo"+tiempo);
        System.out.println("Estilo"+estilo);

    }
}
