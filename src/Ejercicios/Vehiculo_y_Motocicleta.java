package Ejercicios;
class Vehiculo {
    public void encender() {
        System.out.println("El vehículo enciende");
    }
}

class Motocicleta extends Vehiculo {
    @Override
    public void encender() {
        System.out.println("La motocicleta enciende con botón");
    }
}

public class Vehiculo_y_Motocicleta {
	public static void main(String[] args) {
        Vehiculo v = new Motocicleta();
        v.encender();
    }
}
/*
Explicación:

- Cómo se aplico herencia:
  La clase Motocicleta hereda de Vehiculo utilizando "extends",
  lo que permite reutilizar el comportamiento general de un vehículo.

- Qué métodos se sobreescribieron:
  Se sobrescribió el método encender() para mostrar un comportamiento específico
  de una motocicleta.

- Casos de prueba utilizados:
  En el main se creó un objeto Motocicleta usando una referencia de tipo Vehiculo.
  Luego se llamó al método encender() para demostrar que se ejecuta el método
  del objeto real (polimorfismo).
*/
