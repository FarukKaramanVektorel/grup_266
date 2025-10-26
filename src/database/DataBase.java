package database;

public abstract class DataBase implements IDataBase {
	private String url;
	private String username;
	private String password;
	private String dbName;
	private boolean connection;
	private boolean session;
	
	public DataBase(String url, String username, String password,String dbName) {
		super();
		this.url = url;
		this.username = username;
		this.password = password;
		this.connection=false;
		this.dbName=dbName;		
	}
	
	public final void open() {
		System.out.println("Session açıldı");
	}

	
	public final void close() {
		System.out.println("session kapatıldı");
		setSession(false);

	}
	public void connect() {
		System.out.println(getUrl() + " adresine, " + getUsername() + " kullanıcısı ile baglanıldı");
		
		setConnection(true);
	}
	public final void disconnect() {
		System.out.println("Sunucu ile bağlantı koparıldı");
		setConnection(false);
	}
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isConnection() {
		return connection;
	}

	public void setConnection(boolean connection) {
		this.connection = connection;
	}

	public boolean isSession() {
		return session;
	}

	public void setSession(boolean session) {
		this.session = session;
	}
	public String getDbName() {
		return dbName;
	}
	public void setDbName(String dbName) {
		this.dbName = dbName;
	}
	
	
	
	

}
