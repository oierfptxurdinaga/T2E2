package erronka2;

import java.util.Date;

public class Gestorea extends Erabiltzailea{
	
	private String Saila;

	public Gestorea(String id, String izena, String abizena, String email, String erabiltzaileIzena, Date jaiotzedata,
			String rola, String saila) {
		super(id, izena, abizena, email, erabiltzaileIzena, jaiotzedata, rola);
		Saila = saila;
	}

	public String getSaila() {
		return Saila;
	}

	public void setSaila(String saila) {
		Saila = saila;
	}

	@Override
	public String toString() {
		return "Gestorea [Saila=" + Saila + "]";
	}
	

}
