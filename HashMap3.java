package estructuraDatos;

import java.util.HashMap;

public class HashMap3 {

	public static void main(String[] args) {
		HashMap<String, Double> productos = new HashMap<>();

       
        productos.put("Pan", 2500.0);
        productos.put("Leche", 3000.0);
        productos.put("Huevos", 12000.0);

     
        String productoBuscar = "Leche";

        if (productos.containsKey(productoBuscar)) {
            System.out.println("Precio de " + productoBuscar + ": $" + productos.get(productoBuscar));
        } else {
            System.out.println("Producto no encontrado");
        }

	}

}
