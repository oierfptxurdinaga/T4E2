package e2T4;

public class Plana {

	private Integer id;
	private String izena;
	private Double prezioa;
	private String data;
	private String kokapena;
	private Integer gentmax;
	private Integer gentapuntatuta;
	
	public Plana(Integer id, String izena, Double prezioa, String data, String kokapena, Integer gentmax,
			Integer gentapuntatuta) {
		super();
		this.id = id;
		this.izena = izena;
		this.prezioa = prezioa;
		this.data = data;
		this.kokapena = kokapena;
		this.gentmax = gentmax;
		this.gentapuntatuta = gentapuntatuta;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getIzena() {
		return izena;
	}

	public void setIzena(String izena) {
		this.izena = izena;
	}

	public Double getPrezioa() {
		return prezioa;
	}

	public void setPrezioa(Double prezioa) {
		this.prezioa = prezioa;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getKokapena() {
		return kokapena;
	}

	public void setKokapena(String kokapena) {
		this.kokapena = kokapena;
	}

	public Integer getGentmax() {
		return gentmax;
	}

	public void setGentmax(Integer gentmax) {
		this.gentmax = gentmax;
	}

	public Integer getGentapuntatuta() {
		return gentapuntatuta;
	}

	public void setGentapuntatuta(Integer gentapuntatuta) {
		this.gentapuntatuta = gentapuntatuta;
	}

	@Override
	public String toString() {
		return "Plana [id=" + id + ", izena=" + izena + ", prezioa=" + prezioa + ", data=" + data + ", kokapena="
				+ kokapena + ", gentmax=" + gentmax + ", gentapuntatuta=" + gentapuntatuta + "]";
	}
	
	
	public String csvDatuakPrestatu() {
	    return csvDatuakPrestatu(",");
	}
	
	public String csvDatuakPrestatu(String sep) {
		return id +sep+ izena +sep+ prezioa +sep+ data +sep+ kokapena +sep+ gentmax +sep+ gentapuntatuta;
	}
	
	
	
}


