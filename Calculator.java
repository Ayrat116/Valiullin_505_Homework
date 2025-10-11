import java.util.Scanner;

public class Calculator{
	public static void main(String[] args){
		
	Scanner scanner = new Scanner(System.in);
	
	System.out.println("Как тебя зовут?");
	String name = scanner.next();
	
	System.out.println(name + "Выбери тип операции: '+' '-' '\' '*'");
	String operation = scanner.next();
	
	System.out.println("Напиши первое число");
	int num1 = scanner.nextInt();
	
	System.out.println("Напиши второе число");
	int num2 = scanner.nextInt();
	
	switch(operation){
		case "+":
			int a = num1 + num2;
			System.out.println(num1 + " + " + num2 + " = " + a);
			break; 
		case "-":
			int b = num1 - num2;
			System.out.println(num1 + " - " + num2 + " = " + b);
			break;
		case "*":
			int c = num1*num2;
			System.out.println(num1 + " * " + num2 + " = " + c);
		break;
		case "/":
			double num1B = num1;
			double num2B = num2;
			double d = num1B / num2B;
			if(num2!=0){
				System.out.println(num1 + " / " + num2 + " = " + d);
			} else {
				System.out.println("Делить на ноль нельзя!");
			}
	}
	scanner.close();
	}
}