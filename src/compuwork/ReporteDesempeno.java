package compuWork;

public class ReporteDesempeno {

    public void reporteIndividual(Empleado e){

        System.out.println("REPORTE EMPLEADO");
        e.mostrarInfo();

        if(e.getSalario() > 2000){
            System.out.println("Desempeño: Excelente");
        }
        else if(e.getSalario() > 1200){
            System.out.println("Desempeño: Bueno");
        }
        else{
            System.out.println("Desempeño: Regular");
        }

    }

    public void reporteDepartamento(Departamento d){

        System.out.println("REPORTE DEL DEPARTAMENTO: " + d.getNombre());
        d.mostrarEmpleados();

    }

}