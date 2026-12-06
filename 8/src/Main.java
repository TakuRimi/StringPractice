public class Main {
    public static void main(String[] args) {
        String text = "I am 198";
        int count = 0;

        for(int i = 0; i < text.length(); i++){
          if(Character.isDigit(text.charAt(i))){
            count++;
          }
        }
        System.out.println(count);
    }
}