package opgave04;

public class Opgave4 {
    public static void main(String[] args) {
        System.out.println(reverse("APRILSNAR"));
        System.out.println(reverse("RANSLIRPA"));
    }

    public static String reverse(String s) {
        String result;
        if (s.isEmpty()) {
            result = "";
        } else {
            result = reverse(s.substring(1)) + s.charAt(0);
        }
        return result;
    }
}
