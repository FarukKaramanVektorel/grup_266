package database;

public class PostgreSql extends DataBase {

	public PostgreSql(String url, String username, String password) {
		super(url, username, password, "PostgreSql");
		// TODO Auto-generated constructor stub
	}

	@Override
	public void create(String data) {
		if (!isSession()) {
			open();			
		} 
		System.out.println(data +" "+getDbName() +"'e kaydedildi");
		close();

	}

	@Override
	public void read(int id) {
		if (!isSession()) {
			open();			
		} 
		System.out.println(getDbName() +"'de "+id +" IDli kayıt okundu");
		close();

	}

	@Override
	public void update(String newData, int id) {
		if (!isSession()) {
			open();			
		} 
		System.out.println(id + " IDli kayıt "+newData+" ile değiştirildi "+getDbName());
		close();

	}

	@Override
	public void delete(int id) {
		if (!isSession()) {
			open();			
		} 
		System.out.println(id + " IDli kayıt silindi "+getDbName());
		close();

	}


}
