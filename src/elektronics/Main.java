package elektronics;

public class Main {

	public static void main(String[] args) {
		SmartPhone sp=new SmartPhone("Z Phone", 2, 0.01);
		sp.calculate();
		sp.call();
		sp.game();
		sp.sendEmail("İnşaatın betonunu sula", "amelecavusu@amele.com");
		sp.sendMessage("Eve gelirken ekmek almayı unutma");

	}

}
