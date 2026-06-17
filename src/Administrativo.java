public class Administrativo  extends Empleado{
    private String departamento;

    public Administrativo(String nombre, double salarioBase, String departamento) {
        super(nombre, salarioBase);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Administrativo{" +
                "departamento='" + departamento + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", complemento =" + calcularComplemento() +
                '}';
    }

    @Override
    public double calcularComplemento() {
        return 150;
    }
}
