package modelos;

/*
 -----------------------------------------------------
 Clase: GestorProyectos
 -----------------------------------------------------
 Clase hija que hereda de Empleado.

 Representa a un empleado con rol de gestión.
 Aplica:
 ✔ Herencia
 ✔ Polimorfismo
 -----------------------------------------------------
 */
public class GestorProyectos extends Empleado {

    /*
     ===== CONSTRUCTOR =====
     Llama al constructor de la clase padre
     usando super().
     */
    public GestorProyectos(String documento, String nombre, double salarioBase) {
        super(documento, nombre, salarioBase);
    }

    /*
     ===== SOBRESCRITURA =====
     Se redefine el cálculo del salario.
     */
    @Override
    public double calcularSalario() {
        return salarioBase + 1000; // Mayor bono
    }
}