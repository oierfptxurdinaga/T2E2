package erronka2;

import java.util.Scanner;

public class BabesTxurdiMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean programaOn = true;
		String katea = "";
		int aukera;
		BabesTxurdiMetodoak.erabiltzaileakKargatu();
		do {
			do {
			    System.out.println("Saioa hasi?");
			    System.out.println("1-Bai");
			    System.out.println("2-Ez");
			    katea = sc.nextLine().trim();

			    if (!katea.equals("1") && !katea.equals("2")) {
			        System.out.println("Aukera okerra. Sartu 1 edo 2.");
			    }
			} while (!katea.equals("1") && !katea.equals("2"));
			aukera = Integer.parseInt(katea);
		switch (aukera) {
		case 1:
			String rola = BabesTxurdiMetodoak.login();			
			programaOn = true;
			switch (rola.toUpperCase()) {
			case "A":
				BabesTxurdiMetodoak.menuAdmin();
				break;
			case "G":
				BabesTxurdiMetodoak.menuGestorea();
				break;
			case "B":
				BabesTxurdiMetodoak.menuBezeroa();
				break;
			}
			break;
		case 2:
			System.out.println("Eskerrik asko programa erabiltzeagatik");
			programaOn = false;
			break;
			default:
				System.out.println("Aukera okerra, saiatu berriro");
		}
	} while(programaOn == true);
}
}