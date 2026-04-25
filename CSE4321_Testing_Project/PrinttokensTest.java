public class PrinttokensTest {

    public static void main(String[] args) {

        runTest("is_keyword(\"and\")", true, Printtokens.is_keyword("and"));
        runTest("is_keyword(\"hello\")", false, Printtokens.is_keyword("hello"));

        runTest("is_identifier(\"abc123\")", true, Printtokens.is_identifier("abc123"));
        runTest("is_identifier(\"123abc\")", false, Printtokens.is_identifier("123abc"));

        safeNumTest("123", true);
        safeNumTest("12a", false);

        runTest("is_comment(\";abc\")", true, Printtokens.is_comment(";abc"));
        runTest("is_comment(\"hello\")", false, Printtokens.is_comment("hello"));

        runTest("token_type(\"and\")", Printtokens.keyword, Printtokens.token_type("and"));
        runTest("token_type(\"@@@\")", Printtokens.error, Printtokens.token_type("@@@"));
    }

    static void runTest(String name, boolean expected, boolean actual) {
        System.out.println(name + " | Expected: " + expected + " | Actual: " + actual);
    }

    static void runTest(String name, int expected, int actual) {
        System.out.println(name + " | Expected: " + expected + " | Actual: " + actual);
    }

    static void safeNumTest(String input, boolean expected) {
        try {
            boolean actual = Printtokens.is_num_constant(input);
            System.out.println("is_num_constant(\"" + input + "\") | Expected: " + expected + " | Actual: " + actual);
        } catch (Exception e) {
            System.out.println("is_num_constant(\"" + input + "\") | Expected: " + expected + " | Actual: CRASHED with " + e.getClass().getSimpleName());
        }
    }
}