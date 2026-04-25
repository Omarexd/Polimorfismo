package Ejercicios;
class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra");
    }
}
public class Animal_y_perro {
	public static void main(String[] args) {
        Animal miAnimal = new Perro(); 
        miAnimal.hacerSonido(); 
    }
}

