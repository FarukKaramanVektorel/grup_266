package database;

public class Main {

	public static void main(String[] args) {
		// PostgreSql, MySql, MsSql, Oracle, FileSystem
		// DataBase, IDataBase 
		// DataBase, DataBaseImpl
		
		MySql mysql=new MySql("12.45.896.45:3306", "root", "passW0rd");
		Oracle oracle=new Oracle("986.45.25.12:1459", "orauser", "1234");
		PostgreSql postgre=new PostgreSql("986.45.25.12:1459", "orauser", "1234");
		MsSql mssql=new MsSql("986.45.25.12:1459", "orauser", "1234");
		FileSytemDB fs=new FileSytemDB("D:\\db\\logs");
		DataBaseManager.start(mysql);
		
		

	}

}
