import java.io.FileReader;
import java.math.BigInteger;
import java.util.*;
import com.google.gson.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter test case (1 or 2): ");
        int tc = sc.nextInt();

        if (tc != 1 && tc != 2) {
            System.out.println("Invalid test case. Only 1 or 2 allowed.");
            return;
        }

        String filename = (tc == 1) ? "src/input1.json" : "src/input2.json";

        Gson gson = new Gson();
        JsonObject json = gson.fromJson(new FileReader(filename), JsonObject.class);

        JsonObject keys = json.getAsJsonObject("keys");
        int k = keys.get("k").getAsInt();

        List<BigInteger> xs = new ArrayList<>();
        List<BigInteger> ys = new ArrayList<>();

        for (int i = 1; i <= k; i++) {
            JsonObject obj = json.getAsJsonObject(String.valueOf(i));
            int base = obj.get("base").getAsInt();
            String value = obj.get("value").getAsString();

            BigInteger y = new BigInteger(value, base);

            xs.add(BigInteger.valueOf(i));
            ys.add(y);
        }

        BigInteger C = lagrange(xs, ys, BigInteger.ZERO);
        System.out.println("Constant term C = " + C);
    }


    // Exact Lagrange interpolation using BigInteger
    static BigInteger lagrange(List<BigInteger> xs, List<BigInteger> ys, BigInteger x) {
        BigInteger result = BigInteger.ZERO;
        int k = xs.size();

        for (int i = 0; i < k; i++) {

            BigInteger term = ys.get(i);
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i != j) {
                    numerator = numerator.multiply(x.subtract(xs.get(j)));
                    denominator = denominator.multiply(xs.get(i).subtract(xs.get(j)));
                }
            }

            BigInteger frac = term.multiply(numerator).divide(denominator);
            result = result.add(frac);
        }

        return result;
    }
}
