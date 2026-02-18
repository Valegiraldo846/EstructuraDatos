package estructuraDatos;

import java.util.ArrayList;

public class ArrayList2 {

	public static void main(String[] args) {
		ArrayList<String> lista = new ArrayList<>();
        lista.add("Pan");
        lista.add("Leche");
        lista.add("Huevos");

        lista.remove("Leche");

        System.out.println(lista);

	}

}
