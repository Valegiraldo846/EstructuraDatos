package estructuraDatos;

import java.util.Hashtable;

public class HashTable2 {

	public static void main(String[] args) {
		Hashtable<String, Integer> stock = new Hashtable<>();
        stock.put("Arroz", 10);

        System.out.println(stock.containsKey("Arroz"));
        System.out.println(stock.containsKey("Azucar"));

	}

}
