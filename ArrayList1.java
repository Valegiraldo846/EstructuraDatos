package estructuraDatos;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		ArrayList<String> tareas = new ArrayList<>();

	     tareas.add("Estudiar Java");
	     tareas.add("Hacer práctica");
	     tareas.add("Subir a GitHub");

	     for (int i = 0; i < tareas.size(); i++) {
	    	 System.out.println(tareas.get(i));
		}

	}

}
