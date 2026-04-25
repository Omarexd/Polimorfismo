package Ejercicios;
class Trabajador {
    public double calcularPago() {
        return 0;
    }
}

class TrabajadorPorHora extends Trabajador {
    double horas, pagoHora;

    public TrabajadorPorHora(double horas, double pagoHora) {
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularPago() {
        return horas * pagoHora;
    }
}

public class Trabajador_y_TrabajadorPorHora {
	 public static void main(String[] args) {
	        Trabajador t = new TrabajadorPorHora(8, 25);
	        System.out.println("Pago: Q" + t.calcularPago());
	    }
}
