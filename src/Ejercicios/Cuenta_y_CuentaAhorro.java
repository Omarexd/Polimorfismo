package Ejercicios;
class Cuenta {
    double saldo;

    public void depositar(double monto) {
        saldo += monto;
    }
}

class CuentaAhorro extends Cuenta {
    @Override
    public void depositar(double monto) {
        double interes = monto * 0.05;
        saldo += monto + interes;
    }
}

public class Cuenta_y_CuentaAhorro {
	public static void main(String[] args) {
        Cuenta cuenta = new CuentaAhorro();
        cuenta.depositar(100);
        System.out.println("Saldo: " + cuenta.saldo);
    }
}
