public class Main {

    // Multiply two polynomials (arrays of coefficients)
    public static double[] multiplyPolynomials(double[] p1, double[] p2) {
        double[] result = new double[p1.length + p2.length - 1];
        for (int i = 0; i < p1.length; i++) {
            for (int j = 0; j < p2.length; j++) {
                result[i + j] += p1[i] * p2[j];
            }
        }
        return result;
    }

    // Convert a number string from any base to decimal integer
    public static int convertToDecimal(String value, int base) {
        return Integer.parseInt(value, base);
    }

    public static void main(String[] args) {
        // Manually define roots as (base, value)
        // Example: roots = { {"10", "4"}, {"2", "111"}, {"10", "12"} }
        String[][] roots = {
                { "10", "4" },
                { "2", "111" },
                { "10", "12" }
        };

        // k = number of roots to use
        int k = 3;

        // Convert roots to decimal integers
        int[] decimalRoots = new int[k];
        for (int i = 0; i < k; i++) {
            int base = Integer.parseInt(roots[i][0]);
            String val = roots[i][1];
            decimalRoots[i] = convertToDecimal(val, base);
        }

        // Start polynomial with coefficient array representing 1
        double[] poly = { 1.0 };

        // Multiply (x - root) for each root
        for (int root : decimalRoots) {
            double[] nextPoly = { 1.0, -root };
            poly = multiplyPolynomials(poly, nextPoly);
        }

        // Print polynomial coefficients
        System.out.println("Polynomial coefficients:");
        for (double coeff : poly) {
            System.out.print(coeff + " ");
        }
        System.out.println();
    }
}
