package estructuraDatos;

import java.util.Hashtable;

public class HashTable1 {

	public static void main(String[] args) {
		Hashtable<String, String> contactos = new Hashtable<>();

        contactos.put("300111222", "Ana");
        contactos.put("300333444", "Luis");

        System.out.println("Contacto: " + contactos.get("300111222"));
    }
	
	}


