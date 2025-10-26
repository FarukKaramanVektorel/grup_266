
public class Baglama extends TelliMuzikAleti {
	public Baglama() {
		super("Bağlama");
	}
	@Override
	public void telDegistir() {
		System.out.println(getName()+" teli değiştirildi");
	}
	@Override
	public void sesVer() {
		System.out.println("tin tin tin");
	}
	@Override
	public void akordEt() {
		System.out.println(getName()+" akord edildi");
	}

}
