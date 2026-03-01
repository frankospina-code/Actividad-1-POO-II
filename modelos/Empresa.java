package modelos;
import java.util.ArrayList;
import java.util.List;

/*
 -----------------------------------------------------
 Clase: Empresa
 -----------------------------------------------------
 Representa una empresa dentro del sistema.

 Atributos:
 - nit: Identificación tributaria
 - nombre: Nombre de la empresa
 - direccion: Dirección física
 - ciudad: Ciudad donde está ubicada
 - empleados: Lista de empleados asociados

 Relación:
 Una empresa puede tener múltiples empleados
 (relación uno a muchos).

 Conceptos aplicados:
 ✔ Encapsulamiento
 ✔ Uso de colecciones (ArrayList)
 ✔ Asociación entre clases
 -----------------------------------------------------
 */
public class Empresa {

    // ===== ATRIBUTOS =====
    private String nit;
    private String nombre;
    private String direccion;
    private String ciudad;

    // Lista dinámica para almacenar empleados
    private List<Empleado> empleados;

    /*
     ===== CONSTRUCTOR =====
     Inicializa todos los atributos de la empresa
     y crea una lista vacía de empleados.
     */
    public Empresa(String nit, String nombre, String direccion, String ciudad) {
        this.nit = nit;
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.empleados = new ArrayList<>();
    }

    /*
     Método que permite agregar un empleado
     a la empresa y establecer la relación inversa.
     */
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        empleado.setEmpresa(this);
    }

    // ===== GETTERS =====

    public String getNit() {
        return nit;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    /*
     Retorna la cantidad de empleados asociados.
     */
    public int cantidadEmpleados() {
        return empleados.size();
    }

    /*
     Sobrescritura del método toString()
     Permite mostrar información completa
     de la empresa.
     */
    @Override
    public String toString() {
        return "Empresa{" +
                "nit='" + nit + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", cantidadEmpleados=" + empleados.size() +
                '}';
    }
}