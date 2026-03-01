package modelos;

/*
 -----------------------------------------------------
 Clase: Desarrollador
 -----------------------------------------------------
 Clase hija que HEREDA de Empleado.

 Aplica:
 ✔ Herencia
 ✔ Polimorfismo (sobrescribe calcularSalario)

 Tiene un atributo adicional propio:
 - lenguaje de programación
 -----------------------------------------------------
 */
public class Desarrollador extends Empleado {

    // Atributo exclusivo del desarrollador
    private String lenguaje;

    /*
     ===== CONSTRUCTOR =====
     Usa super(...) para llamar al constructor
     de la clase padre (Empleado).
     */
    public Desarrollador(String documento, String nombre, double salarioBase, String lenguaje) {
        super(documento, nombre, salarioBase);
        this.lenguaje = lenguaje;
    }

    // ===== GETTER =====
    public String getLenguaje() {
        return lenguaje;
    }

    /*
     ===== SOBRESCRITURA =====
     Se modifica el comportamiento del método
     calcularSalario heredado de Empleado.
     */
    @Override
    public double calcularSalario() {
        return salarioBase + 500; // Bono adicional
    }
}