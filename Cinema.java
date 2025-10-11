import java.util.Scanner;

public class Cinema {
	public static void main(String[] args){
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Бюджет Вани");
		int moneyVania = scanner.nextInt(); 
		System.out.println("Бюджет Андрея");
		int moneyAndrey = scanner.nextInt(); 
		System.out.println("Минимальный бюджет для Кати");
		int moneyKatia = scanner.nextInt(); 
		System.out.println("Бюджет Вики");
		int moneyVika = scanner.nextInt();
		
		int moneyAndrey2 = moneyAndrey + 200;
		int moneyVika2 = moneyVika - 200;
		
		int step3D = 35; 
		int step2D = 27; 
		
		double discount = 0.85;
		double priceUp = 1.05; 
		
		int priceTicket3D = 0; 
		int priceTicket2D = 0; 
		double priceTicket3DDiscount = 0; 
		double priceTicket2DDiscount = 0; 
		
		boolean canGoTo3D = true; 
		boolean canGoTo2D = true;
		
		if (canGoTo3D){
			for (int price3D = 0; price3D <= moneyVania; price3D += step3D){
				// проверяем условие для минимальной цены билета
				if (price3D > moneyKatia){
					priceTicket3D = price3D;
					priceTicket3DDiscount = priceTicket3D*discount;
					break;
				}
			}
		}
		
		if (canGoTo3D == false){
			if (canGoTo2D){
				for (int price2D = 0; price2D<=moneyVania; price2D += step2D){
					if (price2D > moneyKatia){
						priceTicket2D = price2D;
						priceTicket2DDiscount = priceTicket2D*discount;
						break;
					}
				}
			}
		}
		
		
		
		int[] mesta = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};
		
		for (int i=0; i <=6; i++){
			mesta[i] = 0;
		}
		for (int i=10; i <=12; i++){
			mesta[i] = 0;
		}
		for (int i=14; i <=16; i++){
			mesta[i] = 0;
		}
		for (int i=21; i <=23; i++){
			mesta[i] = 0;
		}
		for (int i=25; i <=29; i++){
			mesta[i] = 0;
		}
		
		for (int i=0; i<=26; i++){
			if (mesta[i]==1 & mesta[i+1]==1 & mesta[i+2]==1 & mesta[i+3]==1){
				System.out.println("Номера мест:");
				System.out.println(i+3+1);
				System.out.println(i+2+1);
				System.out.println(i+1+1);
				System.out.println(i+1);
				
				int a = i+3+1;
				int b = i+2+1;
				int c = i+1+1;
				int d = i+1;
				int obsh = 0;
				
				if (a >= 10 & a<=20){
					System.out.println("Цена за место " + a + " со скидкой " + "=" + priceTicket3DDiscount*1.05);
					obsh += priceTicket3DDiscount*1.05;
				} else {
					System.out.println("Цена за место " + a + " со скидкой " + "=" + priceTicket3DDiscount);
					obsh += priceTicket3DDiscount;
				}
				
				if (b >= 10 & b<=20){
					System.out.println("Цена за место " + b + " без скидки " + "=" + priceTicket3D*1.05);
					obsh += priceTicket3D*1.05;
				} else {
					System.out.println("Цена за место " + b + " без скидки " + "=" + priceTicket3DDiscount);
					obsh += priceTicket3DDiscount;
				}
				
				if (c >= 10 & c<=20){
					System.out.println("Цена за место " + c + " со скидкой " + "=" + priceTicket3DDiscount*1.05);
					obsh += priceTicket3D*1.05;
				} else {
					System.out.println("Цена за место " + c + " со скидкой " + "=" + priceTicket3DDiscount);
					obsh += priceTicket3DDiscount;
				}
				
				if (d >= 10 & d<=20){
					System.out.println("Цена за место " + d + " со скидкой " + "=" + priceTicket3DDiscount*1.05);
					obsh += priceTicket3D*1.05;
				} else {
					System.out.println("Цена за место " + d + " со скидкой " + "=" + priceTicket3DDiscount);
					obsh += priceTicket3DDiscount;
				}
				System.out.println("Общая стоимость = " +obsh);
			}
		}
	}
}