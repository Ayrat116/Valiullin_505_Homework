import java.util.Scanner;
public class Car{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Ключ в кармане? (YES or NO)");
		String s = scan.nextLine();
		
		while (kay(s)==false){
			System.out.println("Возьми ключ и положи в карман");
			System.out.println("Ключ в кармане?");
			s = scan.nextLine();
		}
		
		if (kay(s) == true){
			System.out.println("Вытащи ключ, вставь в замок зажигания и прокрути");
			System.out.println("Машина завелась?");
			String start = scan.nextLine();
			
			while (started(start)==false){
				System.out.println("Открой капот и найди неисправность");
				System.out.println("Исправь неисправнотсь :)");
				System.out.println("Машина завелась?");
				start = scan.nextLine(); 
			}
			
			if (started(start) == true){
				System.out.println("Включи передачу");
				System.out.println("Начни движеиние");
			}
		} 
	
	}
	public static boolean kay(String s){
		boolean haveKay = true;
		if (s.equals("YES")) {
			return haveKay = true;
		}
		else {
			return haveKay = false;
		}
	}
	
	public static boolean started(String s){
		boolean started = true;
		if (s.equals("YES")){
			return started = true;
		} else{
			return started = false;
		}
	}
}