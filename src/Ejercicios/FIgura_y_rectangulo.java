package Ejercicios;
class Figura {
    public double area() {
        return 0;
    }
}

class Rectangulo extends Figura {
    double base, altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}
public class FIgura_y_rectangulo {
	public static void main(String[] args) {
        Figura figura = new Rectangulo(5, 3);
        System.out.println("Área: " + figura.area());
    }
}
