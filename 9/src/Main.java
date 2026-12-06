public class Main {
    public static void main(String[] args) {
        String text = "Programming";

        for(int i = text.length() - 1; i >= 0 ; i--){
            System.out.print(text.charAt(i));
        }
    }
}