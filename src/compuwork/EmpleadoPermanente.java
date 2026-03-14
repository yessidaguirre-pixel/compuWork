package compuWork;

public class EmpleadoPermanente extends Empleado {

    private String beneficios;
    private double salarioFijo;

    public EmpleadoPermanente(int id, String nombre, String documento,
                              double salario, String beneficios, double salarioFijo) {

        super(id, nombre, documento, salario);
        this.beneficios = beneficios;
        this.salarioFijo = salarioFijo;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    public double getSalarioFijo() {
        return salarioFijo;
    }

    public void setSalarioFijo(double salarioFijo) {
        this.salarioFijo = salarioFijo;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Beneficios: " + beneficios);
        System.out.println("Salario fijo: " + salarioFijo);
    }
}