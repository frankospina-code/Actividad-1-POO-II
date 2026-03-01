import java.util.Scanner;
import modelos.*;
import operaciones.*;

/*
 -----------------------------------------------------
 Clase: Main
 -----------------------------------------------------
 Punto de entrada del programa.

 Permite la interacción con el usuario
 mediante un menú por consola.

 Funciones principales:
 ✔ Crear empresas
 ✔ Crear empleados
 ✔ Asignar empleados a empresas
 ✔ Consultar información
 ✔ Calcular salarios
 ✔ Contar empleados

 Conceptos aplicados:
 ✔ Polimorfismo
 ✔ Interfaces como tipo de referencia
 ✔ Control de flujo (switch, do-while)
 ✔ Entrada de datos con Scanner
 -----------------------------------------------------
 */
public class Main {

    public static void main(String[] args) {

        // Scanner permite capturar datos desde teclado
        Scanner sc = new Scanner(System.in);

        /*
         Uso de interfaces como tipo de referencia.
         Esto permite aplicar polimorfismo.
         */
        IOperacionEmpresa opEmpresa = new OperacionEmpresa();
        IOperacionEmpleado opEmpleado = new OperacionEmpleado();

        int opcion;

        /*
         Ciclo que mantiene activo el menú
         hasta que el usuario seleccione salir.
         */
        do {

            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Crear empresa");
            System.out.println("2. Crear empleado");
            System.out.println("3. Listar empresas");
            System.out.println("4. Listar empleados");
            System.out.println("5. Buscar empleado por documento");
            System.out.println("6. Calcular salario empleado");
            System.out.println("7. Contar empleados en empresa");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    /*
                     CREAR EMPRESA
                     Se solicitan todos los atributos
                     incluyendo dirección y ciudad.
                     */
                    System.out.print("Ingrese NIT: ");
                    String nit = sc.nextLine();

                    System.out.print("Ingrese nombre empresa: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese direccion: ");
                    String direccion = sc.nextLine();

                    System.out.print("Ingrese ciudad: ");
                    String ciudad = sc.nextLine();

                    Empresa nuevaEmpresa =
                            new Empresa(nit, nombre, direccion, ciudad);

                    opEmpresa.agregarEmpresa(nuevaEmpresa);

                    System.out.println("Empresa creada correctamente.");
                    break;

                case 2:
                    /*
                     CREAR EMPLEADO
                     */
                    System.out.print("Documento: ");
                    String doc = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreEmp = sc.nextLine();

                    System.out.print("Salario base: ");
                    double salario = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Tipo empleado:");
                    System.out.println("1. Desarrollador");
                    System.out.println("2. Gestor de Proyectos");
                    System.out.println("3. Admin");

                    int tipo = sc.nextInt();
                    sc.nextLine();

                    Empleado emp = null;

                    /*
                     Se aplica polimorfismo:
                     Se instancia una subclase
                     pero se referencia como Empleado.
                     */
                    if (tipo == 1) {
                        System.out.print("Lenguaje: ");
                        String lenguaje = sc.nextLine();
                        emp = new Desarrollador(doc, nombreEmp, salario, lenguaje);
                    } else if (tipo == 2) {
                        emp = new GestorProyectos(doc, nombreEmp, salario);
                    } else {
                        emp = new Admin(doc, nombreEmp, salario);
                    }

                    opEmpleado.agregarEmpleado(emp);

                    /*
                     Asignación del empleado
                     a una empresa existente.
                     */
                    System.out.print("Nombre empresa para asignar: ");
                    String nombreEmpresaAsignar = sc.nextLine();

                    Empresa empresaAsignar =
                            opEmpresa.buscarEmpresa(nombreEmpresaAsignar);

                    if (empresaAsignar != null) {
                        empresaAsignar.agregarEmpleado(emp);
                        System.out.println("Empleado asignado correctamente.");
                    } else {
                        System.out.println("Empresa no encontrada.");
                    }

                    break;

                case 3:
                    System.out.println(opEmpresa.listarEmpresas());
                    break;

                case 4:
                    System.out.println(opEmpleado.listarEmpleados());
                    break;

                case 5:
                    System.out.print("Documento a buscar: ");
                    String docBuscar = sc.nextLine();
                    System.out.println(opEmpleado.buscarPorDocumento(docBuscar));
                    break;

                case 6:
                    System.out.print("Documento: ");
                    String docSal = sc.nextLine();
                    System.out.println("Salario: " +
                            opEmpleado.calcularSalarioEmpleado(docSal));
                    break;

                case 7:
                    System.out.print("Nombre empresa: ");
                    String nomEmp = sc.nextLine();
                    System.out.println("Cantidad empleados: " +
                            opEmpresa.contarEmpleadosEmpresa(nomEmp));
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        // Cierre del Scanner
        sc.close();
    }
}