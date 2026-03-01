package modelos;

/*
 -----------------------------------------------------
 Clase: EmpresaDesarrollo
 -----------------------------------------------------
 Clase hija que hereda de Empresa.

 Representa una empresa especializada
 en desarrollo de software.

 Actualmente no agrega nuevos atributos,
 pero permite especialización futura.

 Aplica:
 ✔ Herencia
 -----------------------------------------------------
 */
public class EmpresaDesarrollo extends Empresa {

    /*
     Constructor que llama al constructor
     de la clase padre usando super().
     */
    public EmpresaDesarrollo(String nit, String nombre,
                             String direccion, String ciudad) {
        super(nit, nombre, direccion, ciudad);
    }
}