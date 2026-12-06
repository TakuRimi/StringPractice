public class Main{
    public static boolean username(String name){
        return name.length() >= 5 && !name.contains(" ");

    }

    public static void main(String[] args){
        String username = "karl";
        if (username(username)) {
            System.out.println("Valid username");
        }
        else {
            System.out.println("Invalid username");
        }
    }
}