package Ejercicios;
class Instrumento {
    public void tocar() {
        System.out.println("El instrumento suena");
    }
}

class Guitarra extends Instrumento {
    @Override
    public void tocar() {
        System.out.println("La guitarra suena");
    }
}
public class Instrumento_y_Guitarra {
	public static void main(String[] args) {
        Instrumento i = new Guitarra();
        i.tocar();
    }
}
