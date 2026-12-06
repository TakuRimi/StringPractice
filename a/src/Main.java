import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write Password");
        String password = scanner.nextLine();
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for(int i = 0; i < password.length(); i++){
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpper = true;
            }

            if (Character.isLowerCase(password.charAt(i))) {
                hasLower = true;
            }

            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
            }

        }
        if(password.length() >= 8 && hasUpper && hasLower && hasDigit){
            System.out.println("Valid password");
        }
        else{
            System.out.println("Invalid password");
        }

    }
}