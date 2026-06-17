import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ClaseGestion claseGestion = new ClaseGestion();


        

        boolean bandera = true;

        System.out.println("---MENU INTERACTIVO");
        System.out.println("Opcion 1 : Contratar conductor ");
        System.out.println("Opcion 2 : Contratar administrativo ");
        System.out.println("Opcion 3 : Eliminar empleado ");
        System.out.println("Opcion 4 : Mostrar Empleados y Nóminas");
        System.out.println("Opcion 5 : salir");


        while (bandera) {
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    // Opción 1: Contratar Conductor
                    //
                    //Solicitar:
                    //
                    //Nombre
                    //Salario base
                    //Tipo de carnet
                    //
                    //Antes de añadir el conductor a la lista:
                    //
                    //Calcular la suma de los salarios base de todos los empleados existentes.
                    //Añadir el salario del nuevo conductor a dicha suma.
                    //Si el total supera la constante SALARIO_MAXIMO, lanzar la excepción SalarioExcedidoException.
                    //
                    //La excepción deberá ser capturada mediante un bloque try-catch para evitar que el programa termine inesperadamente.
                    System.out.println("Nombre del conductor:");
                    String nombreC = sc.next();
                    System.out.println("Salario base:");
                    double salarioC = sc.nextDouble();
                    System.out.println("Tipo de carnet:");
                    String carnetC = sc.next();

                    try {
                        double sumaSalarios = 0;
                        for (Empleado e : claseGestion.trabajadores) {
                            sumaSalarios += e.getSalarioBase();
                        }

                        if (sumaSalarios + salarioC > 8000) { // Usando el valor de SALARIO_MAXIMO
                            throw new SalarioExcedidoException("Error: El salario total excede el límite permitido.");
                        }

                        claseGestion.trabajadores.add(new Conductor(nombreC, salarioC, carnetC));
                        System.out.println("Conductor contratado con éxito.");
                    } catch (SalarioExcedidoException e) {
                        System.out.println(e.getMessage());
                    }





                    break;
                case 2:
                    /*
                    Opción 2: Contratar Administrativo

Solicitar:

Nombre
Salario base
Departamento

Realizar exactamente la misma comprobación del presupuesto que en la opción anterior.

Si se supera el límite salarial, deberá lanzarse la excepción SalarioExcedidoException.
                     */











                    break;
                case 3:
                    // OPCIÓN 3: ELIMINAR EMPLEADO
                    //
                    //El programa deberá solicitar al usuario el nombre del empleado que desea eliminar.
                    //
                    //Una vez introducido el nombre, se buscará dicho empleado dentro del ArrayList que almacena a todos los trabajadores de la empresa.
                    //
                    //- Si el empleado existe, deberá ser eliminado correctamente de la lista.
                    //- Si tras recorrer toda la lista no se encuentra ningún empleado con ese nombre, se deberá lanzar la excepción personalizada EmpleadoNoEncontradoException.
                    //
                    //La excepción deberá ser capturada y controlada adecuadamente para evitar que el programa finalice de forma inesperada, mostrando un mensaje informativo al usuario.
                    System.out.println("Introduce el nombre del empleado a eliminar:");
                    String nombreEliminar = sc.next();
                    boolean encontrado = false;

                    try {
                        for (int i = 0; i < claseGestion.trabajadores.size(); i++) {
                            if (claseGestion.trabajadores.get(i).getNombre().equalsIgnoreCase(nombreEliminar)) {
                                claseGestion.trabajadores.remove(i);
                                System.out.println("Empleado eliminado correctamente.");
                                encontrado = true;
                                break;
                            }
                        }

                        if (!encontrado) {
                            throw new EmpleadoNoEncontradoException("Error: No se ha encontrado al empleado con nombre: " + nombreEliminar);
                        }
                    } catch (EmpleadoNoEncontradoException e) {
                        System.out.println(e.getMessage());
                    }



                    break;
                case 4:
                    // OPCIÓN 4: MOSTRAR EMPLEADOS Y NOMINAS
                    System.out.println("--- Listado de Empleados y Nóminas ---");
                    double totalSalarios = 0;
                    for (Empleado emp : claseGestion.trabajadores) {
                        double nominaTotal = emp.getSalarioBase() + emp.calcularComplemento();
                        System.out.println(emp.toString() + " | Nómina Total: " + nominaTotal);
                        totalSalarios += nominaTotal;
                    }
                    System.out.println("Gasto total en nóminas: " + totalSalarios);



                    break;
                case 5:
                    //salir while
                    bandera = false;
                    System.out.println("Saliendo del programa...");

                    break;

            }
        }

    }
}
