package estructuraDatos;

import java.util.Hashtable;

public class HashTable3 {

	public static void main(String[] args) {

		        Hashtable<Integer, String> productos = new Hashtable<>();
		        productos.put(1, "Teclado");
		        productos.put(2, "Mouse");

		        for (Integer clave : productos.keySet()) {
		            System.out.println(clave + " -> " + productos.get(clave));
		        }
		    }
	}

