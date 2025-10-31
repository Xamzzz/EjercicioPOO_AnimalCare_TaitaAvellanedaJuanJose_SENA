package veterinaria;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Persona> personas = new ArrayList<>();

        // === INGRESO DE VETERINARIO ===
        System.out.println("=== INGRESO DE VETERINARIO ===");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Identificación: ");
        String identificacion = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();
        System.out.print("Salario Base: ");
        double salarioBase = sc.nextDouble();
        sc.nextLine();

        personas.add(new Veterinario(nombre, identificacion, edad, especialidad, salarioBase));

        // === INGRESO DE ASISTENTE ===
        System.out.println("\n=== INGRESO DE ASISTENTE ===");
        System.out.print("Nombre: ");
        String nombreA = sc.nextLine();
        System.out.print("Identificación: ");
        String identificacionA = sc.nextLine();
        System.out.print("Edad: ");
        int edadA = sc.nextInt();
        sc.nextLine();
        System.out.print("Turnos trabajados: ");
        int turnosTrabajados = sc.nextInt();
        System.out.print("Pago por turno: ");
        double pagoPorTurno = sc.nextDouble();
        sc.nextLine();

        personas.add(new Asistente(nombreA, identificacionA, edadA, turnosTrabajados, pagoPorTurno));

        // === INGRESO DE PASANTE ===
        System.out.println("\n=== INGRESO DE PASANTE ===");
        System.out.print("Nombre: ");
        String nombreP = sc.nextLine();
        System.out.print("Identificación: ");
        String identificacionP = sc.nextLine();
        System.out.print("Edad: ");
        int edadP = sc.nextInt();
        System.out.print("Horas de práctica: ");
        int horasPractica = sc.nextInt();
        sc.nextLine();

        personas.add(new Pasante(nombreP, identificacionP, edadP, horasPractica));

        // === MOSTRAR INFORMACIÓN ===
        System.out.println("\n=== INFORMACIÓN PERSONAL ===");
        for (Persona persona : personas) {
            System.out.println("\nTipo de objeto: " + persona.getClass().getSimpleName());
            System.out.println(persona.describir());
            System.out.println("Pago calculado: " + persona.calcularPago());

            if (persona instanceof Veterinario) {
                Veterinario veterinario = (Veterinario) persona;
                System.out.println(veterinario.atenderMascota("Hachiko"));
                System.out.println(veterinario.generarReporte());
            } else if (persona instanceof Asistente) {
                Asistente asistente = (Asistente) persona;
                System.out.println(asistente.prepararEquipo());
            } else if (persona instanceof Pasante) {
                Pasante pasante = (Pasante) persona;
            }
        }

        System.out.println("\n=== FINALIZACIÓN DEL PROGRAMA ===");
        sc.close();
    }
}
