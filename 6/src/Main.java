public class Main{
    public static String extractText(String text){
        if(text.length() >= 4){
            return text.substring(0,4) + text.substring(text.length()-2);
        }
        else{
            return "Text must be longer than 4 characters";
        }
    }

    public static void main(String[] args){
        System.out.println(extractText("super idiot"));

    }
}