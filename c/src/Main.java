public class Main {
    public static void main(String[] args) {
        String text = "banana";
        String checked = "";

        for(int i = 0; i < text.length(); i++){
            int count = 0;
            if(checked.contains(String.valueOf(text.charAt(i)))){
                continue;
            }
            for(int j = 0; j < text.length(); j++){
                if(text.charAt(i) == text.charAt(j)){
                    count++;
                }
            }
            System.out.print(text.charAt(i) +": "+ count);
            System.out.println();
            checked += text.charAt(i);
        }
    }
}