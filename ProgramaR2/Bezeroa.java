package erronka2;

public class Bezeroa extends Erabiltzailea{
	
	private boolean vip;

	public Bezeroa(String id, String izena, String abizena, String email, String postaKodea, String helbidea,
			String jaiotzedata, String erabiltzaileIzena, boolean vip) {
		super(id, izena, abizena, email, postaKodea, helbidea, jaiotzedata, erabiltzaileIzena);
		this.vip = vip;
	}

	public boolean isVip() {
		return vip;
	}

	public void setVip(boolean vip) {
		this.vip = vip;
	}

	@Override
	public String toString() {
		return "Bezeroa [vip=" + vip + ", id=" + id + ", izena=" + izena + ", abizena=" + abizena + ", email=" + email
				+ ", postaKodea=" + postaKodea + ", helbidea=" + helbidea + ", jaiotzedata=" + jaiotzedata
				+ ", erabiltzaileIzena=" + erabiltzaileIzena + "]";
	}

}
