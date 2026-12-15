package erronka2;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class BabesTxurdiMetodoak {
	public static String login() {
		Scanner sc = new Scanner(System.in);
		boolean Sartu;
		String rola = "";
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
					if (zatiak.length == 3 && zatiak[0].equals(Erabiltzailea) && zatiak[1].equals(Pasahitza)) {
						Sartu = true;
						rola = zatiak[2].trim();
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
		} while (!Sartu);
		return rola;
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
	
	public static void menuAdmin() {
	    Scanner sc = new Scanner(System.in);
	    int aukera = 0;
	    do {
	        System.out.println("1-Erabiltzaileak kudeatu");
	        System.out.println("2-Katalogoa kudeatu");
	        System.out.println("3-Erosi katalogotik");
	        System.out.println("4-Itxi Saioa");
	        aukera = sc.nextInt();

	        switch (aukera) {
	            case 1: erabiltzaileKudeaketaMenua();
	                break;
	            case 2:
	                break;
	            case 3:
	                break;
	            case 4:
	                System.out.println("Saioa itxita.");
	                break;
	            default:
	                System.out.println("Hautatu menuko aukeretako bat (1-4)");
	        }
	    } while (aukera != 4);
	}		
	public static void menuGestorea() {
		  Scanner sc = new Scanner(System.in);
		    int aukera = 0;
		    do {
		        System.out.println("1-Katalogoa kudeatu");
		        System.out.println("2-Erosi katalogotik");
		        System.out.println("3-Itxi Saioa");
		        aukera = sc.nextInt();

		        switch (aukera) {
		            case 1:
		                break;
		            case 2:
		                break;
		            case 3:
		                System.out.println("Saioa itxita.");
		                break;
		            default:
		                System.out.println("Hautatu menuko aukeretako bat aukeratu(1-3)");
		        }
		    } while (aukera != 3);
		}		
	
	public static void menuBezeroa() {
		 Scanner sc = new Scanner(System.in);
		    int aukera = 0;
		    do {
		        System.out.println("1-Erosi katalogotik");
		        System.out.println("2-Itxi Saioa");
		        aukera = sc.nextInt();

		        switch (aukera) {
		            case 1:
		                break;
		            case 2:
		                System.out.println("Saioa itxita.");
		                break;
		            default:
		                System.out.println("Hautatu menuko aukeretako bat aukeratu(1-2)");
		        }
		    } while (aukera != 3);	
	}
	public static void erabiltzaileKudeaketaMenua(){
	    Scanner sc = new Scanner(System.in);
	    int aukera = 0;
	    do {
			System.out.println("1-Erabiltzaileak ikusi");
			System.out.println("2-Erabiltzailea sortu");
			System.out.println("3-Editatu erabiltzailea");
			System.out.println("4-Erabiltzailea ezabatu");
			System.out.println("5-Atzera joan");
	        aukera = sc.nextInt();

	        switch (aukera) {
	            case 1:
	                break;
	            case 2:
	                break;
	            case 3:
	                break;
	            case 4:
	                break;
	            case 5:
	            	break;
	            default:
	                System.out.println("Hautatu menuko aukeretako bat aukeratu(1-5)");
	        }
	    } while (aukera != 5);
}}
