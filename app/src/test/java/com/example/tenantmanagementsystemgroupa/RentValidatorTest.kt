package com.example.tenantmanagementsystemgroupa

import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class RentValidatorTest {

    @Test
    fun positiveRentIsValid() {
        assertTrue(RentValidator.isValidRent("5000"))
    }

    @Test
    fun negativeRentIsInvalid() {
        assertFalse(RentValidator.isValidRent("-500"))
    }

    @Test
    fun zeroRentIsInvalid() {
        assertFalse(RentValidator.isValidRent("0"))
    }

    @Test
    fun textRentIsInvalid() {
        assertFalse(RentValidator.isValidRent("abc"))
    }

    @Test
    fun emptyRentIsInvalid() {
        assertFalse(RentValidator.isValidRent(""))
    }
}