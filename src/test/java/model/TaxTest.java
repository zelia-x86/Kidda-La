package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TaxTest {

    // 引数ありコンストラクタとGetterのテスト
    @Test
    public void testTaxConstructorAndGetter() {

        Tax tax1 = new Tax(1, 0.05, "2014-03-31");
        Tax tax2 = new Tax(2, 0.08, "2019-09-30");
        Tax tax3 = new Tax(3, 0.10, null);

        assertEquals(1, tax1.getTaxId());
        assertEquals(0.05, tax1.getRate(), 0.0001);
        assertEquals("2014-03-31", tax1.getEndDate());

        assertEquals(2, tax2.getTaxId());
        assertEquals(0.08, tax2.getRate(), 0.0001);
        assertEquals("2019-09-30", tax2.getEndDate());

        assertEquals(3, tax3.getTaxId());
        assertEquals(0.10, tax3.getRate(), 0.0001);
        assertNull(tax3.getEndDate());
    }

    // デフォルトコンストラクタのテスト
    @Test
    public void testDefaultConstructor() {

        Tax tax = new Tax();

        assertEquals(0, tax.getTaxId());
        assertEquals(0.0, tax.getRate(), 0.0001);
        assertNull(tax.getEndDate());
    }

    // Setterのテスト
    @Test
    public void testSetter() {

        Tax tax = new Tax();

        tax.setTaxId(3);
        tax.setRate(0.10);
        tax.setEndDate(null);

        assertEquals(3, tax.getTaxId());
        assertEquals(0.10, tax.getRate(), 0.0001);
        assertNull(tax.getEndDate());
    }
}