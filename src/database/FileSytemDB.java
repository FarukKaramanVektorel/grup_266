package database;

public class FileSytemDB implements IDataBase {
	private String path;

	public FileSytemDB(String path) {
		super();
		this.path = path;
	}
	

	@Override
	public void create(String data) {
		System.out.println(path+" yoluna "+data +" kaydedidi");

	}

	@Override
	public void read(int id) {
		System.out.println(path+" yolundan "+id +" ID'li kayıt okundu");

	}

	@Override
	public void update(String newData, int id) {
		System.out.println(path+" yoluna "+newData +" güncellendi");

	}

	@Override
	public void delete(int id) {
		System.out.println(path+" yolunda "+id +" silindi");

	}
	public void test() {
		System.out.println("bu bir test yayınıdır...");
	}

}
