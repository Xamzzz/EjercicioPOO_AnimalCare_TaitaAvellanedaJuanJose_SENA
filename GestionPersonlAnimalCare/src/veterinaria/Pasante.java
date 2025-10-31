package veterinaria;

public class Pasante extends Persona {
    private int horasDePractica;

    public Pasante(String nompre, String identificacion, int edad, int horasDePractica) {
        super(nompre, identificacion, edad);
        this.horasDePractica = horasDePractica;
    }

    public int getHorasDePractica() {
        return horasDePractica;
    }

    public void setHorasDePractica(int horasDePractica) {
        this.horasDePractica = horasDePractica;
    }

    @Override
    public String describir() {
        return "Soy un pasante en formacion enla clinica AnimalCare";
    }
    @Override
    public double calcularPago(){
        return horasDePractica * 8000;
    }
}
