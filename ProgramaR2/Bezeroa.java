package erronka2;

import java.util.Date;

public class Bezeroa extends Erabiltzailea{
	
	private String helbidea;
	private boolean vip;
	
	public Bezeroa(String id, String izena, String abizena, String email, String erabiltzaileIzena, Date jaiotzedata,
			String rola, String helbidea, boolean vip) {
		super(id, izena, abizena, email, erabiltzaileIzena, jaiotzedata, rola);
		this.helbidea = helbidea;
		this.vip = vip;
	}

	public String getHelbidea() {
		return helbidea;
	}

	public void setHelbidea(String helbidea) {
		this.helbidea = helbidea;
	}

	public boolean isVip() {
		return vip;
	}

	public void setVip(boolean vip) {
		this.vip = vip;
	}

	@Override
	public String toString() {
		return "Bezeroa [helbidea=" + helbidea + ", vip=" + vip + "]";
	}
}
