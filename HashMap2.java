package estructuraDatos;

import java.util.HashMap;

public class HashMap2 {

	public static void main(String[] args) {
		
		HashMap<String, Integer> puntos = new HashMap<>();
        puntos.put("Steven", 10);
        puntos.put("Steven", puntos.get("Steven") + 5);
        System.out.println(puntos);

	}

}
