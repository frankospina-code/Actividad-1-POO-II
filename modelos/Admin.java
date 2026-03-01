package modelos;

/*
 -----------------------------------------------------
 Clase: Admin
 -----------------------------------------------------
 Clase hija que hereda de Empleado.

 No agrega nuevos atributos ni sobrescribe métodos,
 pero existe para representar un tipo específico
 de empleado.

 Aplica:
 ✔ Herencia
 -----------------------------------------------------
 */
public class Admin extends Empleado {

    /*
     ===== CONSTRUCTOR =====
     Llama al constructor del padre.
     */
    public Admin(String documento, String nombre, double salarioBase) {
        super(documento, nombre, salarioBase);
    }
}