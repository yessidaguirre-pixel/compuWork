package compuWork;

import java.util.LinkedList;

public class GestionarDepartamento {

    private LinkedList<Departamento> departamentos = new LinkedList<>();

    public void crearDepartamento(Departamento d){
        departamentos.add(d);
    }

    public Departamento buscarDepartamento(int id){

        for(Departamento d : departamentos){
            if(d.getIdDepartamento() == id){
                return d;
            }
        }

        return null;
    }

    public void eliminarDepartamento(int id){

        Departamento d = buscarDepartamento(id);

        if(d != null){
            departamentos.remove(d);
            System.out.println("Departamento eliminado");
        }
        else{
            System.out.println("Departamento no encontrado");
        }

    }

    public void mostrarDepartamentos(){

        for(Departamento d : departamentos){
            System.out.println("Departamento: " + d.getNombre());
            d.mostrarEmpleados();
        }

    }

}