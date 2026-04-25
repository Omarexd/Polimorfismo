package Ejercicios;
class Persona {
    public void presentarse() {
        System.out.println("Soy una persona");
    }
}

class Estudiante extends Persona {
    String carnet, carrera;

    public Estudiante(String carnet, String carrera) {
        this.carnet = carnet;
        this.carrera = carrera;
    }

    @Override
    public void presentarse() {
        System.out.println("Carnet: " + carnet + " | Carrera: " + carrera);
    }
}
public class Persona_y_Estudiante {
	public static void main(String[] args) {
        Persona p = new Estudiante("0905-25-7760", "Ingeniería");
        p.presentarse();
    }
}
/*
Explicación:

- Cómo se aplico herencia:
  Se utilizó la palabra clave "extends" para que la clase Estudiante herede de la clase Persona,
  lo que permite reutilizar métodos y comportamientos.

- Qué métodos se sobreescribieron:
  Se sobrescribió el método presentarse() usando @Override para que el Estudiante
  muestre información adicional (carnet y carrera).

- Casos de prueba utilizados:
  En el método main se creó un objeto de tipo Estudiante, pero se guardó en una referencia
  de tipo Persona. Luego se llamó al método presentarse() para demostrar el polimorfismo.
*/

