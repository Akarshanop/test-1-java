public class TestMain {

    static int passed = 0;
    static int failed = 0;
    static int total = 0;

    static void check(String testName, Object actual, Object expected) {
        total++;
        boolean equal;
        if (actual == null && expected == null) {
            equal = true;
        } else if (actual == null || expected == null) {
            equal = false;
        } else {
            equal = actual.equals(expected);
        }

        if (equal) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + testName);
            System.out.println("  Expected: " + expected);
            System.out.println("  Got:      " + actual);
        }
    }

    static void checkDouble(String testName, double actual, double expected) {
        total++;
        if (Math.abs(actual - expected) < 0.001) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + testName);
            System.out.println("  Expected: " + expected);
            System.out.println("  Got:      " + actual);
        }
    }

    public static void main(String[] args) {
        // --- Calculator tests ---
        Calculator calc = new Calculator();
        checkDouble("add(2, 3)", calc.add(2, 3), 5.0);
        checkDouble("add(-1, 1)", calc.add(-1, 1), 0.0);
        checkDouble("subtract(10, 4)", calc.subtract(10, 4), 6.0);
        checkDouble("multiply(3, 7)", calc.multiply(3, 7), 21.0);
        checkDouble("multiply(0, 5)", calc.multiply(0, 5), 0.0);
        check("divide(10, 2)", calc.divide(10, 2), 5.0);
        check("divide(10, 0)", calc.divide(10, 0), null);

        // --- Validator tests ---
        check("validateInput(1, 2)", Validator.validateInput(1, 2), true);
        check("validateInput(1.5, 2)", Validator.validateInput(1.5, 2), true);
        check("validateInput('a', 2)", Validator.validateInput("a", 2), false);
        check("validateOperation('add')", Validator.validateOperation("add"), true);
        check("validateOperation('modulo')", Validator.validateOperation("modulo"), false);

        // --- Formatter tests ---
        check("formatResult add", Formatter.formatResult("add", 2, 3, 5.0), "2 + 3 = 5.0");
        check("formatResult subtract", Formatter.formatResult("subtract", 10, 4, 6.0), "10 - 4 = 6.0");
        check("formatResult divide by zero", Formatter.formatResult("divide", 10, 0, null), "Error: Division by zero");

        // --- Integration tests ---
        check("process add", Main.processExpression(2, 3, "add"), "2 + 3 = 5.0");
        check("process subtract", Main.processExpression(10, 4, "subtract"), "10 - 4 = 6.0");
        check("process multiply", Main.processExpression(3, 7, "multiply"), "3 * 7 = 21.0");
        check("process divide", Main.processExpression(10, 2, "divide"), "10 / 2 = 5.0");
        check("process invalid", Main.processExpression("x", 2, "add"), "Error: Invalid input");

        System.out.println("\nResults: " + passed + "/" + total + " passed, " + failed + " failed");
        System.exit(failed > 0 ? 1 : 0);
    }
}
