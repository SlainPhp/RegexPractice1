import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        System.out.println("Введите номер телефона");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            String phoneNumber = scanner.nextLine();
            boolean validPhoneMumber = phoneNumber.matches("^\\+?\\d{1,3}[ -]*\\d{1,3}(?:[ -]*\\d){5,8}$");
            if(phoneNumber.equals("exit")){
                System.out.println("Программа завершена");
                scanner.close();
                break;
            }
            if (validPhoneMumber == false ) {
                System.out.println("Введите, пожалуйста, верный номер телефона" );
            }

            else{
                System.out.println("Валидный номер телефона");
            }

        }
    }
}