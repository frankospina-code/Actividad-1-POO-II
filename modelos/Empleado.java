package modelos;

/*
 -----------------------------------------------------
 Clase: Empleado
 -----------------------------------------------------
 Clase base del sistema.
 Representa a cualquier tipo de empleado dentro
 de una empresa.

 Es la SUPERCLASE de:
 - Desarrollador
 - GestorProyectos
 - Admin

 Aplica el concepto de:
 ✔ Encapsulamiento
 ✔ Herencia
 ✔ Polimorfismo
 -----------------------------------------------------
 */
public class Empleado {

    // ===== ATRIBUTOS =====
    // Protected permite que las clases hijas puedan acceder
    protected String documento;
    protected String nombre;
    protected double salarioBase;
    protected Empresa empresa; // Relación con Empresa

    /*
     ===== CONSTRUCTOR =====
     Método especial que se ejecuta cuando se crea un objeto.
     Inicializa los atributos básicos del empleado.
     */
    public Empleado(String documento, String nombre, double salarioBase) {
        this.documento = documento;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    /*
     ===== MÉTODO calcularSalario =====
     Devuelve el salario base.
     Puede ser sobrescrito por las clases hijas
     (polimorfismo).
     */
    public double calcularSalario() {
        return salarioBase;
    }

    // ===== GETTERS (métodos de acceso - lectura) =====

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    // ===== SETTER (método de modificación) =====

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    /*
     ===== MÉTODO toString =====
     Sobrescribe el método de la clase Object.
     Permite mostrar el objeto como texto.
     */
    @Override
    public String toString() {
        return "Empleado{" +
                "documento='" + documento + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", empresa=" + (empresa != null ? empresa.getNombre() : "Sin empresa") +
                '}';
    }
}