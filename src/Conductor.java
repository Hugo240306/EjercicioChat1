public class Conductor extends Empleado{
    private String tipoCarnet;

    public Conductor(String nombre, double salarioBase, String tipoCarnet) {
        super(nombre, salarioBase);
        this.tipoCarnet = tipoCarnet;
    }

    public String getTipoCarnet() {
        return tipoCarnet;
    }

    public void setTipoCarnet(String tipoCarnet) {
        this.tipoCarnet = tipoCarnet;
    }

    @Override
    public String toString() {
        return "Conductor{" +
                "tipoCarnet='" + tipoCarnet + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", Complemto=" + calcularComplemento() +
                '}';
    }

    @Override
    public double calcularComplemento() {
        return salarioBase*0.15;
    }
}
