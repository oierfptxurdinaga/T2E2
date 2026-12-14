package erronka2;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class BabesTxurdiMetodoak {
	public static void login() {
        Scanner sc = new Scanner(System.in);
		boolean Sartu;
		do {
			Sartu = false;
			Path ruta = myUtils.getFilePath("src\\erronka2\\Erabiltzaileak.txt");
		System.out.println("Sartu zure erabiltzailea");
		String Erabiltzailea = sc.nextLine();
		System.out.println("Sartu zure pasahitza");
		String Pasahitza = sc.nextLine();
		try {
		    Scanner fitxategiSc = new Scanner(ruta);
		    while (fitxategiSc.hasNextLine()) {
		        String lerroa = fitxategiSc.nextLine();
		        String[] zatiak = lerroa.split(";");
		        if (zatiak[0].equals(Erabiltzailea) && zatiak[1].equals(Pasahitza)) {
		            Sartu = true;
		            break;
		        }
		    }
		    fitxategiSc.close();
		} catch (Exception e) {
		    System.out.println("Errorea fitxategia irakurtzean");
		}
		if (Sartu) {
		    System.out.println("Sartu zara programan");
		} else {
		    System.out.println("Erabiltzailea edo pasahitza txarto daude");
		}
		} while(!Sartu);
	}
	
	public static class myUtils {
		public static Path getFilePath(String inPath) {
	       Path path = Path.of(inPath);
	       if (!Files.exists(path)) {
	           System.err.println("Ez da existitzen");
	       }
	       return path;
		}
	}
	
	public static void main(String[] args) {
		login();
		
	}

}
