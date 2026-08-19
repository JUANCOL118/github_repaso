public abstract class deportistas {
    protected String nombre;
    protected  int edad;
    protected String pais;
    protected  int horas_entrenamiento;

    public deportistas() {
    }

    public deportistas(String nombre, int edad, String pais, int horas_entrenamiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.horas_entrenamiento = horas_entrenamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getHoras_entrenamiento() {
        return horas_entrenamiento;
    }

    public void setHoras_entrenamiento(int horas_entrenamiento) {
        this.horas_entrenamiento = horas_entrenamiento;
    }

    @Override
    public String toString() {
        return "deportistas{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", horas_entrenamiento=" + horas_entrenamiento +
                '}';
    }
    public void mostrarInformacion(){
        System.out.println("nombre: "+ nombre);
        System.out.println("edad: "+ edad);
        System.out.println("pais: "+ pais);
        System.out.println("horasEntrenamiento: "+ horas_entrenamiento);

    }

    public abstract double calcularRendimiento();
}

