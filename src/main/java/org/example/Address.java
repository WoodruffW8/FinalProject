package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 * Represents a Canadian address with a street number, street, city,
 * province, and postal code.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {

    private int streetNo;
    private String street;
    private String city;
    private Province province;

    @Setter(lombok.AccessLevel.NONE) // we write our own setter below
    private String postalCode;
    /**
     * Checks if a postal code is valid. It must have 6 characters and follow
     * the format CDCDCD, where C is a letter and D is a digit (e.g. A1B2C3).
     * @param postalCode the postal code to check
     * @return true if the postal code is valid, false otherwise
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }
        for (int i = 0; i < postalCode.length(); i++) {
            if (i % 2 == 0) {
                // even positions (0, 2, 4) must be letters
                if (!Character.isLetter(postalCode.charAt(i))) {
                    return false;
                }
            } else {
                // odd positions (1, 3, 5) must be digits
                if (!Character.isDigit(postalCode.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }
    /**
     * Creates an address. If the postal code is valid, all fields are set and the
     * postal code is stored in uppercase, otherwise every field is set to null
     * (streetNo is set to 0 because an int cannot be null).
     * @param streetNo the street number
     * @param street the street name
     * @param city the city
     * @param province the province
     * @param postalCode the postal code, in the format CDCDCD
     */
    public Address(int streetNo, String street, String city,
                   Province province, String postalCode) {

        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0; // an int cannot be null, so 0 is used
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }
    /**
     * Sets the postal code in uppercase, only if it is valid.
     * If it is invalid, the old postal code is kept.
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}