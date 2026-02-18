package estructuraDatos;

public class ArrayEjercicio3 {
	
 public static void main(String[] args) {
	 
	 String[] nombres = {"Carlos", "Valeria", "Steven"};
     String buscado = "Steven";
     boolean encontrado = false;

     for (int i = 0; i < nombres.length; i++) {
     	if (nombres[i].equals(buscado)) {
             encontrado = true;
             break;
         }
		} 

     System.out.println("Encontrado: " + encontrado);
	
  }
}
