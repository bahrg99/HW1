public class Assignment01Q01 {
    public static void main(String[] args) {
        for (String w : args) {
            if (w.charAt(0) % 5 == 0) {
                System.out.println(w.charAt(0));
            }
        }
    }
}