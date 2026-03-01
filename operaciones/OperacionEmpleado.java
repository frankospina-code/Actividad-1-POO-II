package operaciones;
import java.util.ArrayList;
import java.util.List;
import modelos.Empleado;

/*
 -----------------------------------------------------
 Clase: OperacionEmpleado
 -----------------------------------------------------
 Implementa la interface IOperacionEmpleado.

 Aquí se define la lógica real de los métodos.

 Aplica:
 ✔ Implementación de interface
 ✔ Polimorfismo
 ✔ Uso de colecciones (ArrayList)
 -----------------------------------------------------
 */
public class OperacionEmpleado implements IOperacionEmpleado {

    /*
     Lista que almacena todos los empleados.
     Se usa ArrayList para poder agregar dinámicamente.
     */
    private final List<Empleado> empleados = new ArrayList<>();

    /*
     Implementación del método agregarEmpleado.
     Añade el empleado a la lista.
     */
    @Override
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    /*
     Retorna todos los empleados almacenados.
     */
    @Override
    public List<Empleado> listarEmpleados() {
        return empleados;
    }

    /*
     Recorre la lista buscando coincidencia
     por documento.
     */
    @Override
    public Empleado buscarPorDocumento(String documento) {
        for (Empleado e : empleados) {
            if (e.getDocumento().equals(documento)) {
                return e;
            }
        }
        return null; // si no existe
    }

    /*
     Usa el método buscarPorDocumento y luego
     aplica polimorfismo con calcularSalario().
     */
    @Override
    public double calcularSalarioEmpleado(String documento) {
        Empleado e = buscarPorDocumento(documento);
        if (e != null) {
            return e.calcularSalario();
        }
        return 0;
    }
}