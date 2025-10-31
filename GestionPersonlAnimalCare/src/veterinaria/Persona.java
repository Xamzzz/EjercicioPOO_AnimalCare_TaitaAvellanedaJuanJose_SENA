package veterinaria;

public abstract class Persona {
    private String nombre;
    private String identificacion;
    private int edad;

    //CONSTRUCTOR
    public Persona(String nompre, String identificacion, int edad) {
        this.nombre = nompre;
        this.identificacion = identificacion;
        this.edad = edad;
    }

    //GETERS Y SETERS
    public String getNompre() {
        return nombre;
    }

    public void setNompre(String nompre) {
        this.nombre = nompre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public abstract String describir();

    public abstract double calcularPago();

}
