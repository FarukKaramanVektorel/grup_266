package elektronics;

public class ElectronicMahcine {
	private String marka;
	private double voltaj;
	private double elektrikTuketimi;
	
	public ElectronicMahcine(String marka, double voltaj, double elektrikTuketimi) {
		super();
		this.marka = marka;
		this.voltaj = voltaj;
		this.elektrikTuketimi = elektrikTuketimi;
	}
	public String getMarka() {
		return marka;
	}
	public void setMarka(String marka) {
		this.marka = marka;
	}
	public double getVoltaj() {
		return voltaj;
	}
	public void setVoltaj(double voltaj) {
		this.voltaj = voltaj;
	}
	public double getElektrikTuketimi() {
		return elektrikTuketimi;
	}
	public void setElektrikTuketimi(double elektrikTuketimi) {
		this.elektrikTuketimi = elektrikTuketimi;
	}
	
	

}
