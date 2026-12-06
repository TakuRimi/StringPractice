public class Main {
    public static void main(String[] args) {
    int count = 0;
    String text = "I like pizza";
    boolean inWord = false;

    for(int i = 0; i < text.length(); i++){
        if(text.charAt(i) == ' '){
            inWord = false;
        }
        else if(inWord == false){
            count++;
            inWord = true;
            }
        }
        System.out.println(count);
    }
}