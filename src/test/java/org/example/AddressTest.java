package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {
    public class addressTest {

        @Test
        public void testValidPostalCode() {
            assertTrue(Address.isPostalCodeValid("A1B2C3"));
        }
        @Test
        public void testInvalidPostalCodeLength() {
            assertFalse(Address.isPostalCodeValid("A1B2C"));
        }
        @Test
        public void testInvalidPostalCodePattern() {
            assertFalse(Address.isPostalCodeValid("ABC123"));
        }
        @Test
        public void testConstructorValidPostalCode() {
            Address address = new Address(
                    123,
                    "Main Street",
                    "Montreal",
                    Province.QC,
                    "a1b2c3"
            );
            assertEquals(123, address.getStreetNo());
            assertEquals("Main Street", address.getStreet());
            assertEquals("Montreal", address.getCity());
            assertEquals(Province.QC, address.getProvince());
            assertEquals("A1B2C3", address.getPostalCode());
        }
        @Test
        public void testConstructorInvalidPostalCode() {
            Address address = new Address(
                    123,
                    "Main Street",
                    "Montreal",
                    Province.QC,
                    "ABC123"
            );
            assertEquals(0, address.getStreetNo());
            assertNull(address.getStreet());
            assertNull(address.getCity());
            assertNull(address.getProvince());
            assertNull(address.getPostalCode());
        }
        @Test
        public void testSetPostalCode() {
            Address address = new Address(
                    123,
                    "Main Street",
                    "Montreal",
                    Province.QC,
                    "A1B2C3"
            );

            address.setPostalCode("d4e5f6");

            assertEquals("D4E5F6", address.getPostalCode());
        }
    }
}
