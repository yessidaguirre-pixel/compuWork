package compuWork;

import java.util.LinkedList;

public class GestionarEmpleados {

    private LinkedList<Empleado> listaEmpleados = new LinkedList<>();

    public LinkedList<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void crearEmpleado(Empleado e) {
        listaEmpleados.add(e);
    }

    public Empleado buscarEmpleado(int id){

        for(Empleado e : listaEmpleados){
            if(e.getId() == id){
                return e;
            }
        }

        return null;
    }

    public void actualizarEmpleado(int id, String nombre, double salario){

        Empleado e = buscarEmpleado(id);

        if(e != null){
            e.setNombre(nombre);
            e.setSalario(salario);
            System.out.println("Empleado actualizado");
        }
        else{
            System.out.println("Empleado no encontrado");
        }

    }

    public void eliminarEmpleado(int id){

        Empleado e = buscarEmpleado(id);

        if(e != null){
            listaEmpleados.remove(e);
            System.out.println("Empleado eliminado");
        }
        else{
            System.out.println("Empleado no encontrado");
        }

    }

    public void mostrarEmpleados(){

        for(Empleado e : listaEmpleados){
            e.mostrarInfo();
            System.out.println("----------------");
        }

    }

}