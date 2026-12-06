public class Main{
    public static String replaceWord(String text){
        return text.replace("java", "programming");
    }

    public static void main(String[] args){
        System.out.println(replaceWord("java java java java Java"));
    }
}
