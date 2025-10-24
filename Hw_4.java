import java.util.Scanner;

public class Hw_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] attributes = {"nickname", "age", "profession", "email", "adress", "instagram"};

        String longestNickname = "";
        int totalAge = 0;
        String[] emails = new String[5];
        String[] professions = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Введите ваш никнейм:");
            String nickname = scan.nextLine();

            System.out.println("Введите ваш возраст:");
            int age = scan.nextInt();
			
            String w = scan.nextLine();

            System.out.println("Введите вашу профессию:");
            professions[i] = scan.nextLine();

            System.out.println("Введите ваш email:");
            emails[i] = scan.nextLine();

            System.out.println("Введите ваш адрес:");
            String address = scan.nextLine();

            System.out.println("Введите ваш Instagram:");
            String instagram = scan.nextLine();

            totalAge += age;
            if (longestNickname.length() < nickname.length()) {
                longestNickname = nickname;
            }
        }

        int uniqueJob = 0;
        for (int i = 0; i < 5; i++) {
            boolean Unique = true;
            for (int j = 0; j < i; j++) {
                if (professions[i].equals(professions[j])) {
                    Unique = false;
                    break;
                }
            }
            if (Unique) {
                uniqueJob++;
            }
        }

        System.out.println("Самый длинный никнейм: " + longestNickname);
        System.out.println("Средний возраст: " + totalAge / 5);
        System.out.println("Количество уникальных профессий: " + uniqueJob);
        System.out.println("Список почтовых адресов:");

        for (String email : emails) {
            String modifiedEmail = email.replaceAll("@", "");
            System.out.println(modifiedEmail);
        }
    }
}