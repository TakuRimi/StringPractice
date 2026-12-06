public class Main {
    public static void main(String[] args) {
    String text = "super";
    String result = "";

    for(int i = 0; i < text.length(); i++){
        char letter = text.charAt(i);
        letter = (char)(letter + 1);

        result += letter;
    }
    System.out.println(result);
    }
}