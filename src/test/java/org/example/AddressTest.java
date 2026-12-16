package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AddressTest {
    @Test
    void testIsPostalCodeValid1() {
        // normal: uppercase valid code
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }
    @Test
    void testIsPostalCodeValid2() {
        // normal: lowercase valid code
        Assertions.assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }
    @Test
    void testIsPostalCodeValid3() {
        // invalid: wrong length (5 characters)
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C"));
    }
    @Test
    void testIsPostalCodeValid4() {
        // invalid: right length, wrong format (digit first)
        Assertions.assertFalse(Address.isPostalCodeValid("1A2B3C"));
    }
    @Test
    void testConstructor1() {
        // normal: valid code, all fields are set
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "H3A1B2");
        Assertions.assertEquals(123, address.getStreetNo());
        Assertions.assertEquals("Main St", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Province.QC, address.getProvince());
        Assertions.assertEquals("H3A1B2", address.getPostalCode());
    }
    @Test
    void testConstructor2() {
        // normal: lowercase valid code is stored in uppercase
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "h3a1b2");
        Assertions.assertEquals("H3A1B2", address.getPostalCode());
    }
    @Test
    void testConstructor3() {
        // invalid: bad format, everything is null (streetNo is 0)
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "123456");
        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }
    @Test
    void testConstructor4() {
        // invalid: null postal code, everything is null (streetNo is 0)
        Address address = new Address(123, "Main St", "Montreal", Province.QC, null);
        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }
    @Test
    void testSetPostalCode1() {
        // normal: valid uppercase code replaces the old one
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "H3A1B2");
        address.setPostalCode("K1A0B1");
        Assertions.assertEquals("K1A0B1", address.getPostalCode());
    }
    @Test
    void testSetPostalCode2() {
        // normal: valid lowercase code is stored in uppercase
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "H3A1B2");
        address.setPostalCode("k1a0b1");
        Assertions.assertEquals("K1A0B1", address.getPostalCode());
    }
    @Test
    void testSetPostalCode3() {
        // invalid: bad format, old code is kept
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "H3A1B2");
        address.setPostalCode("ABCDEF");
        Assertions.assertEquals("H3A1B2", address.getPostalCode());
    }
    @Test
    void testSetPostalCode4() {
        // invalid: null, old code is kept
        Address address = new Address(123, "Main St", "Montreal", Province.QC, "H3A1B2");
        address.setPostalCode(null);
        Assertions.assertEquals("H3A1B2", address.getPostalCode());
    }
}