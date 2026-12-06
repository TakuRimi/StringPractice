public class Main{
    public static String initials(String firstName, String lastName){
        return firstName.charAt(0) + "." +  lastName.charAt(0);
    }

    public static void main(String[] args){
        System.out.println(initials("Ermak", "Dedovich"));
    }
}