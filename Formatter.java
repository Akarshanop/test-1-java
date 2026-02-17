import java.util.HashMap;
import java.util.Map;

public class Formatter {

    private static final Map<String, String> OPERATION_SYMBOLS = new HashMap<>();
    static {
        OPERATION_SYMBOLS.put("add", "+");
        OPERATION_SYMBOLS.put("subtract", "-");
        OPERATION_SYMBOLS.put("multiply", "*");
        OPERATION_SYMBOLS.put("divide", "/");
    }

    public static String formatResult(String operation, double a, double b, Double result) {
        String symbol = OPERATION_SYMBOLS.getOrDefault(operation, "?");

        if (result == null) {
            return "Error: Division by zero";
        }

        // BUG: should use 'result' not recalculate
        return String.format("%.0f %s %.0f = %.1f", a, symbol, b, a + b);
    }
}
