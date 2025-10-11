public class GoingToTheCinema {
	public static void main(String[] args) {
		
		boolean canGoTo3D = true; // Ваня может пойти на 3D
		boolean canGoTo2D = true; // Андрей может пойти на 2D
		
		int maxPrice = 500; // максималная цена билета 
		int moneyAndrey = 400; // бюджет Андрея
		int minPrice = 300; 
		
		int step3D = 35; // шаг цены на 3D
		int step2D = 27; // шаг цены на 2D
		
		double discount = 0.85;
		
		int priceTicket3D = 0; // цена билета 3D
		int priceTicket2D = 0; // цена билета 2D
		double priceTicket3DDiscount = 0; // цена билета 3D со скидкой
		double priceTicket2DDiscount = 0; // цена билета 2D со скидкой
		
		// цена билета на 3D
		if (canGoTo3D){
			for (int price3D = 0; price3D <= maxPrice; price3D += step3D){
				// проверяем условие для минимальной цены билета
				if (price3D > minPrice){
					priceTicket3D = price3D;
					priceTicket3DDiscount = priceTicket3D*discount;
					System.out.println("Рeбята пойдут на 3D фильм");
					System.out.println("Цена билета без скидки = " + priceTicket3D + "рублей");
					System.out.println("Цена со скидкой = " + priceTicket3DDiscount + "рублей");
					// ставим break так как выводит максимальный ответ, а нужен первый(минимальный)
					break;
				}
			}
		}
		
		// цена билета на 2D
		if (canGoTo3D == false){
			if (canGoTo2D){
				for (int price2D = 0; price2D<=maxPrice; price2D += step2D){
					if (price2D > minPrice){
						priceTicket2D = price2D;
						priceTicket2DDiscount = priceTicket2D*discount;
						System.out.println("Рeбята пойдут на 2D фильм");
						System.out.println("Цена билета без скидки = " + priceTicket2D + "рублей");
						System.out.println("Цена со скидкой = " + priceTicket2DDiscount + "рублей");
						break;
					}
				}
			}
		}
		
		if (canGoTo3D == false & canGoTo2D == false){
			System.out.println("Ребята не пойдут на фильм");
		}
	}
}