package erronka2;

import java.util.Date;

abstract class Erabiltzailea {
	
	protected String id;
	protected String izena;
	protected String abizena;
	protected String email;
	protected String erabiltzaileIzena;
	protected Date jaiotzedata;
	protected String rola;
	
	public Erabiltzailea(String id, String izena, String abizena, String email, String erabiltzaileIzena,
			Date jaiotzedata, String rola) {
		super();
		this.id = id;
		this.izena = izena;
		this.abizena = abizena;
		this.email = email;
		this.erabiltzaileIzena = erabiltzaileIzena;
		this.jaiotzedata = jaiotzedata;
		this.rola = rola;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIzena() {
		return izena;
	}

	public void setIzena(String izena) {
		this.izena = izena;
	}

	public String getAbizena() {
		return abizena;
	}

	public void setAbizena(String abizena) {
		this.abizena = abizena;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getErabiltzaileIzena() {
		return erabiltzaileIzena;
	}

	public void setErabiltzaileIzena(String erabiltzaileIzena) {
		this.erabiltzaileIzena = erabiltzaileIzena;
	}

	public Date getJaiotzedata() {
		return jaiotzedata;
	}

	public void setJaiotzedata(Date jaiotzedata) {
		this.jaiotzedata = jaiotzedata;
	}

	public String getRola() {
		return rola;
	}

	public void setRola(String rola) {
		this.rola = rola;
	}

	@Override
	public String toString() {
		return "Erabiltzailea [id=" + id + ", izena=" + izena + ", abizena=" + abizena + ", email=" + email
				+ ", erabiltzaileIzena=" + erabiltzaileIzena + ", jaiotzedata=" + jaiotzedata + ", rola=" + rola + "]";
	}
}



