package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.Item;

public class ItemMenuDisplayDBAccessTest {

    @Test
    public void testSearchAllItem() throws Exception {

        ItemMenuDisplayDBAccess dao =
            new ItemMenuDisplayDBAccess();

        ArrayList<Item> list = dao.searchAllItem();

        assertNotNull(list);

        for (Item item : list) {
            assertNotNull(item);
            assertNotNull(item.getItemId());
            assertNotNull(item.getItemName());
        }
    }
}
