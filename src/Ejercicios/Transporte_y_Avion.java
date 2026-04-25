package Ejercicios;
class Transporte {
    public void moverse() {
        System.out.println("El transporte se mueve");
    }
}

class Avion extends Transporte {
    @Override
    public void moverse() {
        System.out.println("El avión vuela");
    }
}

public class Transporte_y_Avion {
	public static void main(String[] args) {
        Transporte t = new Avion();
        t.moverse();
    }
}
