package operaciones;

import modelos.Empleado;
import java.util.List;

/*
 -----------------------------------------------------
 Interface: IOperacionEmpleado
 -----------------------------------------------------
 Define las operaciones que se pueden realizar
 sobre los empleados.

 Una interface:
 ✔ Solo declara métodos (no los implementa)
 ✔ No puede instanciarse
 ✔ Obliga a las clases que la implementan
   a definir estos métodos

 Aplica:
 ✔ Abstracción
 ✔ Polimorfismo
 -----------------------------------------------------
 */
public interface IOperacionEmpleado {

    /*
     Agrega un empleado a la colección.
     */
    void agregarEmpleado(Empleado empleado);

    /*
     Retorna la lista completa de empleados.
     */
    List<Empleado> listarEmpleados();

    /*
     Busca un empleado por su documento.
     Retorna el objeto si lo encuentra.
     */
    Empleado buscarPorDocumento(String documento);

    /*
     Calcula el salario de un empleado
     usando su documento.
     */
    double calcularSalarioEmpleado(String documento);
}