package veterinaria;

public class Asistente extends Persona {
    private int turnosTrabajados;
    private double pagoPorTurno;

    public Asistente(String nompre, String identificacion, int edad, int turnosTrabajados, double pagoPorTurno) {
        super(nompre, identificacion, edad);
        this.turnosTrabajados = turnosTrabajados;
        this.pagoPorTurno = pagoPorTurno;
    }

    public int getTurnosTrabajados() {
        return turnosTrabajados;
    }

    public void setTurnosTrabajados(int turnosTrabajados) {
        this.turnosTrabajados = turnosTrabajados;
    }

    public double getPagoPorTurno() {
        return pagoPorTurno;
    }

    public void setPagoPorTurno(double pagoPorTurno) {
        this.pagoPorTurno = pagoPorTurno;
    }

    @Override
    public String describir() {
        return "Soy un asitente Veterinario";
    }

    @Override
    public double calcularPago() {
        return turnosTrabajados * pagoPorTurno;
    }

    public String prepararEquipo(){
        return "El asistente preparo el equipo medico";
    }
}
