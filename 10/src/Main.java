public class Main {
    public static void main(String[] args) {
    String text = "I love burgers";
    String reverse = "";
        text = text.toLowerCase();
        for(int i = text.length() - 1; i >= 0 ; i--){
            reverse += Character.toLowerCase(text.charAt(i));
        }
        if(text.equals(reverse)) {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}