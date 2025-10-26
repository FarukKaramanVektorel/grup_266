package elektronics;

public class SmartPhone extends Phone implements ISmartPhone,ISorf{

	public SmartPhone(String marka, double voltaj, double elektrikTuketimi) {
		super(marka, voltaj, elektrikTuketimi);
	}
	@Override
	public void call() {
		System.out.println("Arama yapılıyor");		
	}
	@Override
	public void sendMessage(String message) {
		System.out.println(message+" gönderildi...");
	}
	@Override
	public void calculate() {
		System.out.println("Heap makinası çalıştırıldı");
	}
	@Override
	public void game() {
		System.out.println("Oyun oynanıyor");
	}
	@Override
	public void sendEmail(String mesaj, String email) {
		System.out.println(mesaj+", "+email+", adresine gönderildi...");
	}
	@Override
	public void surfWeb(String link) {
		System.out.println(link+" edresinde geziliyor...");
	}

}
