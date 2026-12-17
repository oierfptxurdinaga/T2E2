package erronka2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class BabesTxurdiMetodoak {
	public static ArrayList<Erabiltzailea> erabiltzaileak = new ArrayList<>();
	
	// ****************
	// *LOGIN METODOAK*
	// ****************
	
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
					String[] zatiak = lerroa.split("\\|");
					if (zatiak.length == 3 && zatiak[0].trim().equals(Erabiltzailea) && zatiak[1].trim().equals(Pasahitza)) {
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
	
	public static void erabiltzaileakKargatu() {
	    erabiltzaileak.clear();
	    Path rutaInfo = myUtils.getFilePath("src\\erronka2\\ErabiltzaileInfo.txt");
	    try (Scanner fitxategiSc = new Scanner(rutaInfo)) {
	        while (fitxategiSc.hasNextLine()) {
	            String lerroa = fitxategiSc.nextLine().trim();
	            if (lerroa.isEmpty()) {
	                continue;
	            }
	            String[] zatiak = lerroa.split("\\|");
	            if (zatiak.length >= 9) {
	                String id = zatiak[0].trim();
	                String rola = zatiak[1].trim();
	                String izena = zatiak[2].trim();
	                String abizena = zatiak[3].trim();
	                String email = zatiak[4].trim();
	                String postaKodea = zatiak[5].trim();
	                String helbidea = zatiak[6].trim();
	                String jaiotzeData = zatiak[7].trim();
	                String erabiltzaileIzena = zatiak[8].trim();

	                switch (rola.toUpperCase()) {
	                    case "A":
	                        erabiltzaileak.add(new Administratzailea(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData, erabiltzaileIzena));
	                        break;
	                    case "G":
	                        if (zatiak.length >= 10) {
	                            String saila = zatiak[9].trim();
	                            erabiltzaileak.add(new Gestorea(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData, erabiltzaileIzena, saila));
	                        }
	                        break;
	                    case "B":
	                        if (zatiak.length >= 10) {
	                            boolean vip = Boolean.parseBoolean(zatiak[9].trim());
	                            erabiltzaileak.add(new Bezeroa(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData, erabiltzaileIzena, vip));
	                        }
	                        break;
	                }
	            }
	        }
	    } catch (Exception e) {
	        System.out.println("Errorea ErabiltzaileInfo.txt fitxategia irakurtzean.");
	    }
	}
	
	// ****************
	// *ADMIN METODOAK*
	// ****************
	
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
	            case 2: KatalogoKudeaketaMenua();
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
	
	public static void erabiltzaileKudeaketaMenua(){
	    Scanner sc = new Scanner(System.in);
	    int aukera = 0;
	    do {
			System.out.println("1. Erabiltzaileak ikusi");
			System.out.println("2. Erabiltzailea sortu");
			System.out.println("3. Editatu erabiltzailea");
			System.out.println("4. Erabiltzailea ezabatu");
			System.out.println("5. Atzera joan");
	        aukera = sc.nextInt();

	        switch (aukera) {
	            case 1:
	            	erabiltzaileakIkusi();
	                break;
	            case 2: 
	            	erabiltzaileaSortu();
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
}
	
	public static void KatalogoKudeaketaMenua(){
		 Scanner sc = new Scanner(System.in);
		    int aukera = 0;
		    do {
		System.out.println("1. Produktuak gehitu.");
		System.out.println("2. Erakutsi produktuak.");
		System.out.println("3. Produktuak modifikatu.");
		System.out.println("4. Produktuak kendu.");
		System.out.println("5. Atzera joan");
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
	}
	public static void erabiltzaileakIkusi() {
		if (erabiltzaileak.isEmpty()) {
			System.out.println("Ez dago erabiltzailerik erregistratuta.");
		} else {
			for (Erabiltzailea Erabiltzailea:erabiltzaileak) {
				System.out.println(Erabiltzailea);
			}
		}
		
	}
	public static void erabiltzaileaSortu() {
		 Scanner sc = new Scanner(System.in);
		    int aukera = 0;
		    String id = String.valueOf(erabiltzaileak.size() + 1);
		    String izena;
		    String abizena;
		    String email;
		    String postaKodea;
		    String helbidea;
		    String jaiotzeData;
		    String erabiltzaileIzena;
		    String pasahitza;
			String rola = "";
			String saila = null;
			Boolean vip = null;

		    	System.out.println("Sartu izena: ");
		    	izena = sc.nextLine().trim();
		    	System.out.println("Sartu abizena: ");
		    	abizena = sc.nextLine().trim();
		    	System.out.println("Sartu email: ");
		    	email = sc.nextLine().trim();
		    	System.out.println("Sartu postakodea: ");
		    	postaKodea = sc.nextLine().trim();
		    	System.out.println("Sartu helbidea:");
		    	helbidea = sc.nextLine().trim();
		    	System.out.println("Sartu zure jaiotze data: ");
		    	jaiotzeData = sc.nextLine().trim();
		    	System.out.println("Sartu erabiltzailearen izena(Izen onekin logina egingo duzu, ¡¡¡GOGORATU!!!):");
		    	erabiltzaileIzena = sc.nextLine().trim();
		    	System.out.println("Sortu pasahitz bat(Pasahitzarekin logina egingo duzu, ¡¡¡GOGORATU!!!):");
		    	pasahitza = sc.nextLine().trim();
			    do {
		    	System.out.println("Zer usuario mota sortu nahi duzu?");
		    	System.out.println("1. Administratzailea");
		    	System.out.println("2. Gestorea");
		    	System.out.println("3. Bezeroa");
		    	aukera = sc.nextInt();
		    	sc.nextLine();
				 switch (aukera) {
		            case 1:
		            	rola = "A";
		            	erabiltzaileak.add(new Administratzailea(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData , erabiltzaileIzena));
		                break;
		            case 2:
		            	rola = "G";
		            	System.out.println("Sartu zaila:");
		            	saila = sc.nextLine();
		            	erabiltzaileak.add(new Gestorea(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData , erabiltzaileIzena, saila));
		                break;
		            case 3:
		            	rola = "B";
		            	System.out.println("Membresia dekozu?");
		            	String vipda = sc.nextLine();
		            	if (vipda.equalsIgnoreCase("Bai")) {
		            		vip = true;
		            	} else {
		            		vip = false;
		            	}
		            	erabiltzaileak.add(new Bezeroa(id, izena, abizena, email, postaKodea, helbidea, jaiotzeData , erabiltzaileIzena, vip));
		                break;
		                default: 
		                	System.out.println("Hautatu menuko aukeretako bat aukeratu(1-3)");
		                }
		    } while (aukera < 1 || aukera > 3);
			    
			    Path rutaLogin = myUtils.getFilePath("src\\erronka2\\Erabiltzaileak.txt");
			    try (BufferedWriter bwLogin = new BufferedWriter(new FileWriter(rutaLogin.toFile(), true))) {
			        bwLogin.write(erabiltzaileIzena + " | " + pasahitza + " | " + rola);
			        bwLogin.newLine();
			    } catch (IOException e) {
			        System.out.println("Errorea Erabiltzaileak.txt fitxategian idaztean.");
			    }

			    String infoLerroa = id + " | " + rola + " | " + izena + " | " + abizena + " | " + email + " | " + postaKodea + " | " + helbidea + " | " + jaiotzeData + " | " + erabiltzaileIzena;

			    if (rola.equals("G")) {
			        infoLerroa += " | " + saila;
			    } else if (rola.equals("B")) {
			        infoLerroa += " | " + vip;
			    }

			    Path rutaInfo = myUtils.getFilePath("src\\erronka2\\ErabiltzaileInfo.txt");
			    try (BufferedWriter bwInfo = new BufferedWriter(new FileWriter(rutaInfo.toFile(), true))) {
			        bwInfo.write(infoLerroa);
			        bwInfo.newLine();
			    } catch (IOException e) {
			        System.out.println("Errorea ErabiltzaileInfo.txt fitxategian idaztean.");
			    }
	}
	
	// *****************
	// *BEZERO METODOAK*
	// *****************
	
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
		    } while (aukera != 2);	
	}
	
	// ******************
	// *GESTORE METODOAK*
	// ******************
	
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
}
