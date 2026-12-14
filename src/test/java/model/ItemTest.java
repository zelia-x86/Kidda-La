package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class ItemTest {

    // 引数ありコンストラクタとGetterのテスト
    @Test
    public void testItemConstructorAndGetter() {

        Item item = new Item("D001", "コーラ", "NULL", 120);

        assertEquals("D001", item.getItemId());
        assertEquals("コーラ", item.getItemName());
        assertEquals("NULL", item.getSize());
        assertEquals(120, item.getPrice());
    }

    // デフォルトコンストラクタのテスト
    @Test
    public void testDefaultConstructor() {

        Item item = new Item();

        assertEquals(null, item.getItemId());
        assertEquals(null, item.getItemName());
        assertEquals(null, item.getSize());
        assertEquals(0, item.getPrice());
    }

    // Setterのテスト
    @Test
    public void testSetter() {

        Item item = new Item();

        item.setItemId("D002");
        item.setItemName("烏龍茶");
        item.setSize("NULL");
        item.setPrice(120);

        assertEquals("D002", item.getItemId());
        assertEquals("烏龍茶", item.getItemName());
        assertEquals("NULL", item.getSize());
        assertEquals(120, item.getPrice());
    }
}
