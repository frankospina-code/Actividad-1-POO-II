package operaciones;
import java.util.ArrayList;
import java.util.List;
import modelos.Empresa;

/*
 -----------------------------------------------------
 Clase: OperacionEmpresa
 -----------------------------------------------------
 Implementa IOperacionEmpresa.

 Contiene la lógica para gestionar empresas.

 Aplica:
 ✔ Implementación de interface
 ✔ Uso de listas dinámicas
 -----------------------------------------------------
 */
public class OperacionEmpresa implements IOperacionEmpresa {

    // Lista que almacena empresas
    private final List<Empresa> empresas = new ArrayList<>();

    /*
     Agrega una empresa a la lista.
     */
    @Override
    public void agregarEmpresa(Empresa empresa) {
        empresas.add(empresa);
    }

    /*
     Retorna todas las empresas registradas.
     */
    @Override
    public List<Empresa> listarEmpresas() {
        return empresas;
    }

    /*
     Busca empresa por nombre.
     */
    @Override
    public Empresa buscarEmpresa(String nombre) {
        for (Empresa e : empresas) {
            if (e.getNombre().equals(nombre)) {
                return e;
            }
        }
        return null;
    }

    /*
     Cuenta empleados usando el método
     cantidadEmpleados() de Empresa.
     */
    @Override
    public int contarEmpleadosEmpresa(String nombre) {
        Empresa e = buscarEmpresa(nombre);
        if (e != null) {
            return e.cantidadEmpleados();
        }
        return 0;
    }
}