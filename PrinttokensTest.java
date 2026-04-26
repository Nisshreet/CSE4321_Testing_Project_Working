import static org.junit.Assert.*;
import org.junit.Test;

public class PrinttokensTest {

    @Test
    public void testKeyword() {
        assertTrue(Printtokens.is_keyword("and"));
        assertFalse(Printtokens.is_keyword("hello"));
    }

    @Test
    public void testIdentifierValid() {
        assertTrue(Printtokens.is_identifier("abc123"));
    }

    @Test
    public void testIdentifierInvalid() {
        assertFalse(Printtokens.is_identifier("123abc"));
    }

    @Test
    public void testComment() {
        assertTrue(Printtokens.is_comment(";abc"));
        assertFalse(Printtokens.is_comment("hello"));
    }

    @Test
    public void testTokenTypeKeyword() {
        assertEquals(Printtokens.keyword, Printtokens.token_type("and"));
    }

    @Test
    public void testTokenTypeError() {
        assertEquals(Printtokens.error, Printtokens.token_type("@@@"));
    }

    @Test
    public void testNumberConstant() {
        assertTrue(Printtokens.is_num_constant("123"));
    }
}