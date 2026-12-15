package dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.Tax;

public class TaxSearchDBAccessTest {

    @Test
    public void testSearchCurrentTax() throws Exception {

        TaxSearchDBAccess dao = new TaxSearchDBAccess();

        Tax tax = dao.searchCurrentTax();

        assertNotNull(tax);
        assertEquals(3, tax.getTaxId());
        assertEquals(0.10, tax.getRate(), 0.0001);
        assertNull(tax.getEndDate());
    }
}
