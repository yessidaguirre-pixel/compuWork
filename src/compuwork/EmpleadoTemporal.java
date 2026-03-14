package compuWork;

public class EmpleadoTemporal extends Empleado {

    private String fechaInicio;
    private String fechaFin;
    private double salarioPorHora;

    public EmpleadoTemporal(int id, String nombre, String documento,
                            double salario, String fechaInicio,
                            String fechaFin, double salarioPorHora) {

        super(id, nombre, documento, salario);
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.salarioPorHora = salarioPorHora;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getSalarioPorHora() {
        return salarioPorHora;
    }

    public void setSalarioPorHora(double salarioPorHora) {
        this.salarioPorHora = salarioPorHora;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Fecha inicio: " + fechaInicio);
        System.out.println("Fecha fin: " + fechaFin);
        System.out.println("Salario por hora: " + salarioPorHora);
    }
}