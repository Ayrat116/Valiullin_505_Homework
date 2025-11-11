import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;

public class independentWork {
	public static void main(String[] args) {
		int[] game = {0,0};
		Scanner scan = new Scanner(System.in);
		int coins = 2;
		int coins2 = 2;
		System.out.println("Выбери игру: 'monetka' ... (здесь должны были быть еще игры, но их не будет)");
		String choice = scan.nextLine();	
		if ("monetka".matches("(\\s*|\\w*)(monet)\\s*|\\w*")){
			System.out.println("Первый тур (2 раунда) у тебя 2 монеты");
			System.out.println("Раунд 1");
			System.out.println("Выбери 'eagle' или 'tails'");
			String monetaChoice = scan.nextLine();
			if (monetaChoice.equals(orelOrReshka())){
				System.out.println("Поздравляю, ты заработал одну монету");
				coins++;
			} else {
				System.out.println("Не угадал( Повезет в следующий раз");
				coins--;
					
			}
			System.out.println("Остаток монет - " + coins);
			System.out.println("второй раунд");

			System.out.println("Выбери 'eagle' или 'tails'");
			String monetaChoice2 = scan.nextLine();
			if (monetaChoice.equals(orelOrReshka())){
				System.out.println("Поздравляю, ты заработал одну монету");
				coins++;
			} else {
				System.out.println("Не угадал( Повезет в следующий раз");
				coins--;
			}
			System.out.println("Остаток монет - " + coins);
			game[0] = coins;
			
			System.out.println("Второй тур (2 раунда) у тебя 2 монеты");
			System.out.println("Раунд 1");
			System.out.println("Выбери 'eagle' или 'tails'");
			String monetaChoice3 = scan.nextLine();
			if (monetaChoice3.equals(orelOrReshka())){
				System.out.println("Поздравляю, ты заработал одну монету");
				coins2++;
			} else {
				System.out.println("Не угадал( Повезет в следующий раз");
				coins2--;
			}
			
			System.out.println("Остаток монет - " + coins2);
			System.out.println("второй раунд");

			System.out.println("Выбери 'eagle' или 'tails'");
			String monetaChoice4 = scan.nextLine();
			if (monetaChoice4.equals(orelOrReshka())){
				System.out.println("Поздравляю, ты заработал одну монету");
				coins2++;
			} else {
				System.out.println("Не угадал( Повезет в следующий раз");
				coins2--;	
			}
			System.out.println("Остаток монет - " + coins2);
			game[1] = coins2;
		
			System.out.println("Монеты полученные в двух раундах " + Arrays.toString(game));
			
			
			int o = game[0] + game[1]; 
			System.out.println("Итоги! Ты заработал " + o + " монеты");
		}
		else{
			System.out.println("У меня нет такой игры");
		}
	}	
	
	public static String orelOrReshka(){
		Random random = new Random();
		int randomIndex = random.nextInt(2); 
		if (randomIndex == 0){
			return "eagle";
		}
		else{
			return "tails";
		}
	}
	
}