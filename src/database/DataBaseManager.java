package database;
/*
 * Kapsülleme
 * Miras
 * soyutlama
 * çok biçimlilik
 */
public class DataBaseManager {
	public static void start(IDataBase mysql) {
		if(mysql instanceof DataBase) {
			((DataBase) mysql).connect();
		}else if(mysql instanceof FileSytemDB) {
			((FileSytemDB) mysql).test();
		}
		mysql.create("data");
		mysql.read(34);
		mysql.update("data",12);
		mysql.delete(5);
	}
	
	public void nonstatic() {
		System.out.println("non static metod");
	}

}
