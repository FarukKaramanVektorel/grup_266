
public class Zurna extends UflemeliMuzikaleti{
	public Zurna( ) {
		super("Zurna");
	}
	@Override
	public void nefesKontrol() {
		System.out.println(getName()+" nefesini yoracak bir aygıt değildir");		
	}
	@Override
	public void sesVer() {
	System.out.println("düt düt düt");		
	}
	@Override
	public void akordEt() {
		System.out.println(getName()+" akor edilemeyebilir galiba sakni sanırsam");		
	}
	
	

}
