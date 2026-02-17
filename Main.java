public class Main {

    public static String processExpression(Object a, Object b, String operation) {
        if (!Validator.validateInput(a, b)) {
            return "Error: Invalid input";
        }

        double numA = ((Number) a).doubleValue();
        double numB = ((Number) b).doubleValue();
        Calculator calc = new Calculator();
        Double result;

        switch (operation) {
            case "add":
                result = calc.add(numA, numB);
                break;
            case "subtract":
                result = calc.subtract(numA, numB);
                break;
            case "multiply":
                result = calc.multiply(numA, numB);
                break;
            case "divide":
                result = calc.divide(numA, numB);
                break;
            default:
                return "Error: Unknown operation";
        }

        return Formatter.formatResult(operation, numA, numB, result);
    }

    public static void main(String[] args) {
        System.out.println(processExpression(10, 5, "add"));
        System.out.println(processExpression(10, 5, "subtract"));
        System.out.println(processExpression(10, 5, "multiply"));
        System.out.println(processExpression(10, 0, "divide"));
    }
}
