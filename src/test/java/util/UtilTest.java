package util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class UtilTest {

        @Test
        public void testNormalTitleCase() {
            assertEquals("Computer Science", Util.toTitleCase("computer science"));
        }

        @Test
        public void testUppercaseInput() {
            assertEquals("Software Engineering", Util.toTitleCase("SOFTWARE ENGINEERING"));
        }

        @Test
        public void testMixedCaseInput() {
            assertEquals("William Woodruff", Util.toTitleCase("WiLLiAm WoODRufF"));
        }

        @Test
        public void testEmptyString() {
            assertEquals("", Util.toTitleCase(""));
        }

        @Test
        public void testNullString() {
            assertNull(Util.toTitleCase(null));
        }
    }
