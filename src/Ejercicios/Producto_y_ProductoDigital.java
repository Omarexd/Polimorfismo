package Ejercicios;
class Producto {
    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarDescripcion() {
        System.out.println(nombre + " - Q" + precio);
    }
}

class ProductoDigital extends Producto {
    public ProductoDigital(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println(nombre + " (Digital) - Q" + precio);
    }
}
public class Producto_y_ProductoDigital {
	public static void main(String[] args) {
        Producto p = new ProductoDigital("Curso Java", 50);
        p.mostrarDescripcion();
    }
}
/*
Explicación:

- Cómo se aplico herencia:
  La clase ProductoDigital hereda de Producto mediante "extends",
  reutilizando atributos como nombre y precio.

- Qué métodos se sobreescribieron:
  Se sobrescribió el método mostrarDescripcion() para agregar que el producto
  es digital.

- Casos de prueba utilizados:
  En el método main se creó un objeto ProductoDigital pero se almacenó en una
  referencia de tipo Producto. Luego se llamó al método mostrarDescripcion()
  para verificar el comportamiento polimórfico.
*/
