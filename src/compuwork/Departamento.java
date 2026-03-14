package compuWork;

import java.util.LinkedList;

public class Departamento {

    private int idDepartamento;
    private String nombre;
    private LinkedList<Empleado> empleados;

    public Departamento(int idDepartamento, String nombre) {
        this.idDepartamento = idDepartamento;
        this.nombre = nombre;
        empleados = new LinkedList<>();
    }

    public int getIdDepartamento() {
        return idDepartamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarEmpleado(Empleado e){
        empleados.add(e);
    }

    public void quitarEmpleado(Empleado e){
        empleados.remove(e);
    }

    public void mostrarEmpleados(){

        for(Empleado e : empleados){
            e.mostrarInfo();
        }

    }

}