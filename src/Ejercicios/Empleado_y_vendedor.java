package Ejercicios;
class Empleado {
    String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void resumen() {
        System.out.println("Empleado: " + nombre);
    }
}

class Vendedor extends Empleado {
    double comision;

    public Vendedor(String nombre, double comision) {
        super(nombre);
        this.comision = comision;
    }

    @Override
    public void resumen() {
        System.out.println("Vendedor: " + nombre + " | Comisión: " + comision);
    }
}
public class Empleado_y_vendedor {
	public static void main(String[] args) {
        Empleado emp = new Vendedor("Juan", 150.0);
        emp.resumen();
    }
}
