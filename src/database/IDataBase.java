package database;

public interface IDataBase {
	public void create(String data);
	public void read(int id);
	public void update(String newData, int id);
	public void delete(int id);
}
