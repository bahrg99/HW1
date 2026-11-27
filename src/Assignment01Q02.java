public class Assignment01Q02 {
    public static void main(String[] args) {
        double actualPi = Math.PI;
        double approxPi = 0;
        int n = Integer.parseInt(args[0]);

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                approxPi = approxPi + 1.0 / (i * 2 + 1);
            } else {
                approxPi = approxPi + (-1.0) / (i * 2 + 1);
            }
        }
        approxPi = 4 * approxPi;
        System.out.println(approxPi + " " + actualPi);
    }
}