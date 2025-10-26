package elektronics;

public abstract class Phone extends ElectronicMahcine{

	public Phone(String marka, double voltaj, double elektrikTuketimi) {
		super(marka, voltaj, elektrikTuketimi);
		// TODO Auto-generated constructor stub
	}
	public abstract void call();
	
	public abstract void sendMessage(String message);

}
