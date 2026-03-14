package compuWork;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GestionarEmpleados gestorEmpleados = new GestionarEmpleados();
        GestionarDepartamento GestorDepartamento = new GestionarDepartamento();
        ReporteDesempeno reporte = new ReporteDesempeno();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA COMPUWORK =====");
            System.out.println("1. Crear empleado");
            System.out.println("2. Actualizar empleado");
            System.out.println("3. Eliminar empleado");
            System.out.println("4. Crear departamento");
            System.out.println("5. Asignar empleado a departamento");
            System.out.println("6. Mostrar empleados");
            System.out.println("7. Reporte individual empleado");
            System.out.println("8. Reporte por departamento");
            System.out.println("9. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Documento: ");
                    String documento = scanner.nextLine();

                    System.out.print("Salario: ");
                    double salario = scanner.nextDouble();

                    System.out.println("Tipo empleado (1 Permanente / 2 Temporal): ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    if (tipo == 1) {

                        System.out.print("Beneficios: ");
                        String beneficios = scanner.nextLine();

                        System.out.print("Salario fijo: ");
                        double salarioFijo = scanner.nextDouble();

                        Empleado emp = new EmpleadoPermanente(id, nombre, documento, salario, beneficios, salarioFijo);

                        gestorEmpleados.crearEmpleado(emp);

                    } else {

                        System.out.print("Fecha inicio: ");
                        String inicio = scanner.nextLine();

                        System.out.print("Fecha fin: ");
                        String fin = scanner.nextLine();

                        System.out.print("Salario por hora: ");
                        double salarioHora = scanner.nextDouble();

                        Empleado emp = new EmpleadoTemporal(id, nombre, documento, salario, inicio, fin, salarioHora);

                        gestorEmpleados.crearEmpleado(emp);

                    }

                    System.out.println("Empleado creado correctamente");

                    break;

                case 2:

                    System.out.print("ID empleado a actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Nuevo salario: ");
                    double nuevoSalario = scanner.nextDouble();

                    gestorEmpleados.actualizarEmpleado(idActualizar, nuevoNombre, nuevoSalario);

                    break;

                case 3:

                    System.out.print("ID empleado a eliminar: ");
                    int idEliminar = scanner.nextInt();

                    gestorEmpleados.eliminarEmpleado(idEliminar);

                    break;

                case 4:

                    System.out.print("ID departamento: ");
                    int idDep = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nombre departamento: ");
                    String nombreDep = scanner.nextLine();

                    Departamento dep = new Departamento(idDep, nombreDep);

                    GestorDepartamento.crearDepartamento(dep);

                    System.out.println("Departamento creado");

                    break;

                case 5:

                    System.out.print("ID empleado: ");
                    int idEmp = scanner.nextInt();

                    System.out.print("ID departamento: ");
                    int idDepartamento = scanner.nextInt();

                    Empleado e = gestorEmpleados.buscarEmpleado(idEmp);
                    Departamento d = GestorDepartamento.buscarDepartamento(idDepartamento);

                    if (e != null && d != null) {

                        d.agregarEmpleado(e);
                        System.out.println("Empleado asignado al departamento");

                    } else {

                        System.out.println("Empleado o departamento no encontrado");

                    }

                    break;

                case 6:

                    gestorEmpleados.mostrarEmpleados();

                    break;

                case 7:

                    System.out.print("ID empleado: ");
                    int idReporte = scanner.nextInt();

                    Empleado empReporte = gestorEmpleados.buscarEmpleado(idReporte);

                    if (empReporte != null) {

                        reporte.reporteIndividual(empReporte);

                    } else {

                        System.out.println("Empleado no encontrado");

                    }

                    break;

                case 8:

                    System.out.print("ID departamento: ");
                    int idRepDep = scanner.nextInt();

                    Departamento depReporte = GestorDepartamento.buscarDepartamento(idRepDep);

                    if (depReporte != null) {

                        reporte.reporteDepartamento(depReporte);

                    } else {

                        System.out.println("Departamento no encontrado");

                    }

                    break;

                case 9:

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opcion invalida");

            }

        } while (opcion != 9);

    }

}