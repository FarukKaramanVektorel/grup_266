
public abstract class MuzikAleti {
	private String name;
	
	public MuzikAleti(String name) {
		this.name=name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public abstract void sesVer();
	
	public abstract void akordEt();

}
