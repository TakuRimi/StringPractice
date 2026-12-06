public class Main{
    public static void information(String name) {
        System.out.println(name.length());
        System.out.println(name.charAt(0));
        System.out.println(name.charAt(name.length()-1));
        System.out.println(name.toUpperCase());
    }
    public static void main(String[] args){
        information("Papa");

    }
}