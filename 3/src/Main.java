public class Main{
    public static boolean checkerEmail(String email){
        return email.endsWith("@university.edu.");
    }

    public static void main(String[] args){
        String checkerEmail = "SDDAs@university.edu.";

        if (checkerEmail(checkerEmail)) {
            System.out.println("Valid email");
        }
        else {
            System.out.println("Invalid email");
        }
    }
}