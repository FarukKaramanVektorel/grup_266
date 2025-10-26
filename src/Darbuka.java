
public class Darbuka extends VurmaliMuzikAletleri {

	public Darbuka() {
		super("Darbuka");
	}

	@Override
	public void deriKontrolEt() {
		System.out.println(getName() + " derisi kontrol edildi: SAĞLAM");
	}

	@Override
	public void sesVer() {
		System.out.println("Düm tek tek");
	}
	@Override
	public void akordEt() {
		System.out.println(getName()+" akord edildi az daha sıkarsan deri çatlayacak");
	}

}
