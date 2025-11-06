import java.util.Arrays;
public class Hw_7{
	String s = "qwerty";
	public static void main(String[] args){
		String[] s = {"23", "232fdf", "23423e"};
		String a = "qweewq";
		
		a1(a);
		
	}
	public static void a1(String s){
		char[] sa = s.toCharArray();
		boolean t = true;
		int i = 0;
		int j = sa.length()-1;
		while (i<=j){
			if (sa[i] != sa[j]){
				t = false;
				break;
			}
			i++;
			j--;
		}
		if (t == true){
			System.out.println("Слово - палиндром");
		} else{
			System.out.println("Слово - не палиндром");
		}
	}
	public static void a2(String s){
		String slovo = "";
		for (int i=0; i <= s.length()-1; i++){
			if (i == s.indexOf(s.charAt(i))){
				slovo += s.charAt(i);
			}
		}
		System.out.println(slovo);
	}
	public static void a3(String s){
		for (int i = 0; i <= s.length()-1; i++){
			if (s.indexOf(s.charAt(i)) == s.lastIndexOf(s.charAt(i))){
				System.out.println(s.charAt(i));
			}
		}
	}
	public static String a4(String s){
		return s.replace("a", "@");
	}
	public static int a5(String s){
		String[] slov = s.split("\\s+");
		return slov.length;
	}
	public static void a6(String s, String a){
		if (s.equalsIgnoreCase(a)){
			System.out.println("Равны");
		}else{
			System.out.println("Не равны");
		}
	}
	public static void a7(String s){
		if (s.matches("8{1}[0-9]{10}")){
			System.out.println("Номер соответствует номеру РФ");
		} else{
			System.out.println("Номер не соответсвует номеру РФ");
		}
	}
	public static void a8(String s){
		String[] num = s.split("[a-z]+");
		System.out.println(Arrays.toString(num));
	}
	public static void a9(String s){
		String ss = s.replaceAll("\\s+", " ");
		System.out.println(ss);
	}
	public static void a10(String s){
		if (s.matches("\\w+@{1}(email)\\.\\w*")){
			System.out.println("Почта правильная");
		} else {
			System.out.println("Почта неправильная");
		}
	}
	public static String a11(String s, double price){ // доделать
		Pattern pattern = Pattern.compile("[0-9]+\\.{0-1}[0-9]{0-2}")
		double price2 = 
		return "Товар: " + s + ", Цена: " + price + "руб.";
	}
	public static String a12(String[] arr){
		return String.join(";", arr);
	}
}