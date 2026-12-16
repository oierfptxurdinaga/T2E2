package erronka2;


abstract class Erabiltzailea {
	
	protected String id;
	protected String izena;
	protected String abizena;
	protected String email;
	protected String postaKodea;
	protected String helbidea;
	protected String jaiotzedata;
	protected String erabiltzaileIzena;
	
	public Erabiltzailea(String id, String izena, String abizena, String email, String postaKodea, String helbidea,
			String jaiotzedata, String erabiltzaileIzena) {
		super();
		this.id = id;
		this.izena = izena;
		this.abizena = abizena;
		this.email = email;
		this.postaKodea = postaKodea;
		this.helbidea = helbidea;
		this.jaiotzedata = jaiotzedata;
		this.erabiltzaileIzena = erabiltzaileIzena;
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

	public String getPostaKodea() {
		return postaKodea;
	}

	public void setPostaKodea(String postaKodea) {
		this.postaKodea = postaKodea;
	}

	public String getHelbidea() {
		return helbidea;
	}

	public void setHelbidea(String helbidea) {
		this.helbidea = helbidea;
	}

	public String getJaiotzedata() {
		return jaiotzedata;
	}

	public void setJaiotzedata(String jaiotzedata) {
		this.jaiotzedata = jaiotzedata;
	}

	public String getErabiltzaileIzena() {
		return erabiltzaileIzena;
	}

	public void setErabiltzaileIzena(String erabiltzaileIzena) {
		this.erabiltzaileIzena = erabiltzaileIzena;
	}

	@Override
	public String toString() {
		return "Erabiltzailea [id=" + id + ", izena=" + izena + ", abizena=" + abizena + ", email=" + email
				+ ", postaKodea=" + postaKodea + ", helbidea=" + helbidea + ", jaiotzedata=" + jaiotzedata
				+ ", erabiltzaileIzena=" + erabiltzaileIzena + "]";
	}
	
	

}



