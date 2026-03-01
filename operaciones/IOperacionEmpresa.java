package operaciones;
import java.util.List;
import modelos.Empresa;

/*
 -----------------------------------------------------
 Interface: IOperacionEmpresa
 -----------------------------------------------------
 Define las operaciones que se pueden realizar
 sobre las empresas.

 Aplica:
 ✔ Abstracción
 ✔ Contrato de métodos
 -----------------------------------------------------
 */
public interface IOperacionEmpresa {

    /*
     Agrega una empresa.
     */
    void agregarEmpresa(Empresa empresa);

    /*
     Retorna todas las empresas.
     */
    List<Empresa> listarEmpresas();

    /*
     Busca una empresa por nombre.
     */
    Empresa buscarEmpresa(String nombre);

    /*
     Cuenta la cantidad de empleados
     que tiene una empresa.
     */
    int contarEmpleadosEmpresa(String nombre);
}