package edu.tp1.simple;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StringHelperTest {
    @Test
    void isBlankShouldDetectNullEmptyAndSpaces() {
        StringHelper test = new StringHelper();
        assertTrue(test.isBlank(null));
        assertTrue(test.isBlank(""));
        assertTrue(test.isBlank(" "));
        assertFalse(test.isBlank(" a "));
    }

    @Test
    void reverseShouldReverseorReturnNull() {
        StringHelper test = new StringHelper();

        assertEquals("cba", test.reverse("abc"));
        assertEquals("aba", test.reverse("aba"));
        assertNull(test.reverse(null));
    }

    @Test
    void isPalindromeShouldIgnoreCaseAndStripSpaces() {
        assertTrue(new StringHelper().isPalindrome("Kayak"));
        assertTrue(new StringHelper().isPalindrome("n u r s e s r u n"));
        assertFalse(new StringHelper().isPalindrome(null));
        assertFalse(new StringHelper().isPalindrome("test"));
    }

    @Test
    void repeatShouldRepeatStringNTimes(){
        assertEquals("", new StringHelper().repeat("X", 0));
        assertEquals("aaa", new StringHelper().repeat("a", 3));
        assertEquals("nullnull", new StringHelper().repeat(null, 2));
    }

    @Test
    void repeatNegativeShouldThrow(){
        assertThrows(IllegalArgumentException.class, () -> new StringHelper().repeat("x", -1));
    }

    @Test
    void capitalizeShouldHandleCases() {
        assertEquals(null, new StringHelper().capitalize(null));
        assertEquals("Hello", new StringHelper().capitalize("hELLO"));
        assertEquals("A", new StringHelper().capitalize("a"));
    }

    @Test
    void splitWordsShouldSplitIntoSpace() {
        assertArrayEquals(new String[]{"a", "bb", "ccc"}, new StringHelper().splitWords("  a  bb  ccc"));
        assertArrayEquals(new String[]{}, new StringHelper().splitWords(null));
        assertArrayEquals(new String[]{}, new StringHelper().splitWords(" "));
    }
}
