
public class Muzisyen {
	private String name;
	private Baglama baglama;// has a
	
	public Muzisyen(String name, Baglama baglama) {
		super();
		this.name = name;
		this.baglama = baglama;
	}
	
	public void cal() {
		for (int i = 0; i < 100; i++) {
			if(i%50==0) {
				baglama.telDegistir();
			}
			if(i%10==0) {
				baglama.akordEt();
			}	
			baglama.sesVer();			
		}
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Baglama getBaglama() {
		return baglama;
	}
	public void setBaglama(Baglama baglama) {
		this.baglama = baglama;
	}

	

}
