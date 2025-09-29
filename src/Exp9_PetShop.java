
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState cat1 = new Exp9_CatState();
		
		cat1.name = "アメリカンショートヘア";
		cat1.age = 3;
		cat1.weigth = 3.2;
		cat1.bloodType = 'A';
		cat1.pedigree = false;
		
		System.out.println("種類: " + cat1.name 
				+"\n年齢: " + cat1.age 
				+ "\n体重: " + cat1.weigth 
				+ "\n血液型: " + cat1.bloodType 
				+ "\n血統書の有無: " +cat1.pedigree);
		
		Exp9_CatState cat2 = new Exp9_CatState();
		
		cat2.name = "アメリカンカール";
		cat2.age = 4;
		cat2. weigth = 4.0;
		cat2.bloodType = 'B';
		cat2.pedigree = false;
		
		System.out.println("種類: " + cat1.name 
				+"\n年齢: " + cat1.age 
				+ "\n体重: " + cat1.weigth 
				+ "\n血液型: " + cat1.bloodType 
				+ "\n血統書の有無: " +cat1.pedigree);
		
	}
	

}
