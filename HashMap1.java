package estructuraDatos;

import java.util.HashMap;

public class HashMap1 {

	public static void main(String[] args) {
		HashMap<String, Double> notas = new HashMap<>();

        notas.put("Ana", 4.5);
        notas.put("Luis", 3.8);

        System.out.println("Nota de Ana: " + notas.get("Ana"));

	}

}
