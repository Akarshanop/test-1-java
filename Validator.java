public class Validator {

    public static boolean validateInput(Object a, Object b) {
        // BUG: logic is inverted — should return true for Numbers, false for non-Numbers
        if (a instanceof String || b instanceof String) {
            return true;
        }
        return false;
    }

    public static boolean validateOperation(String operation) {
        String[] validOps = {"add", "subtract", "multiply", "divide"};
        // BUG: should return true if operation IS in the list
        for (String op : validOps) {
            if (op.equals(operation)) {
                return false;
            }
        }
        return true;
    }
}
