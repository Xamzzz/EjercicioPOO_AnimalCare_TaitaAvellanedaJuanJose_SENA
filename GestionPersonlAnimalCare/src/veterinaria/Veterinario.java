package veterinaria;

public class Veterinario extends Persona   {
    private String especialidad;
    private double salarioBase;

    //Constructor
    public Veterinario(String nompre, String identificacion, int edad, String especialidad, double salarioBase) {
        super(nompre, identificacion, edad);
        this.especialidad = especialidad;
        this.salarioBase = salarioBase;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String describir() {
        return "Soy un veterinario especilizado en: " + especialidad;
    }
    @Override
    public double calcularPago() {
        System.out.println("\nSalario: ");
        return salarioBase * 1.10;
    }


    public String generarReporte() {
        return "Reporte del veterinario:\n"+
                "Nombre: " + getNompre() +
                "Especialidad: " +especialidad+
                "Pago Calculado: " + calcularPago();
    }

    public String atenderMascota(String nombreMascota){
        return  "El vetrinario atendio a: "+nombreMascota;
    }
}
