public class futbolista extends deportistas {

    private double tiempo_entrenamiento;
    private  String equipo;
    private int goles;

    public futbolista() {
    }

    public futbolista(String nombre, int edad, String pais, int horas_entrenamiento, double tiempo_entrenamiento, String equipo, int goles) {
        super(nombre, edad, pais, horas_entrenamiento);
        this.tiempo_entrenamiento = tiempo_entrenamiento;
        this.equipo = equipo;
        this.goles = goles;
    }

    public double getTiempo_entrenamiento() {
        return tiempo_entrenamiento;
    }

    public void setTiempo_entrenamiento(double tiempo_entrenamiento) {
        this.tiempo_entrenamiento = tiempo_entrenamiento;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    @Override
    public String toString() {
        return "futbolista{" +
                "tiempo_entrenamiento=" + tiempo_entrenamiento +
                ", equipo='" + equipo + '\'' +
                ", goles=" + goles +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", horas_entrenamiento=" + horas_entrenamiento +
                '}';
    }

    @Override
    public double calcularRendimiento() {
        return 0;
    }
}
