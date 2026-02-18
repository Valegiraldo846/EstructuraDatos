package estructuraDatos;

import java.util.ArrayList;

public class ArrayList3 {

	public static void main(String[] args) {
		ArrayList<String> estudiantes = new ArrayList<>();
        estudiantes.add("Ana");
        estudiantes.add("Luis");

        System.out.println(estudiantes.contains("Luis")); // true
        System.out.println(estudiantes.contains("Sofia")); // false

	}

}
