package erronka2;

public class Gestorea extends Erabiltzailea{
	
	private String Saila;

	public Gestorea(String id, String izena, String abizena, String email, String postaKodea, String helbidea,
			String jaiotzedata, String erabiltzaileIzena, String saila) {
		super(id, izena, abizena, email, postaKodea, helbidea, jaiotzedata, erabiltzaileIzena);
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
		return "Gestorea [Saila=" + Saila + ", id=" + id + ", izena=" + izena + ", abizena=" + abizena + ", email="
				+ email + ", postaKodea=" + postaKodea + ", helbidea=" + helbidea + ", jaiotzedata=" + jaiotzedata
				+ ", erabiltzaileIzena=" + erabiltzaileIzena + "]";
	}

}
